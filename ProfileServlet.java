import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import model.ProfileBean;

@WebServlet(name = "ProfileServlet", urlPatterns = {"/ProfileServlet"})
public class ProfileServlet extends HttpServlet {

    // Java DB (Apache Derby) connection settings
    private static final String DB_URL = "jdbc:derby://localhost:1527/StudentProfilesDB";
    private static final String DB_USER = "app";
    private static final String DB_PASS = "app";

    private Connection getConnection() throws SQLException, ClassNotFoundException {
        Class.forName("org.apache.derby.jdbc.ClientDriver");
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
    }

    private String sanitize(String input) {
        if (input == null) return "";
        return input.trim()
                    .replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;")
                    .replace("'", "&#x27;");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        if (action == null) action = "list";

        try {
            if ("delete".equals(action)) {
                deleteProfile(request.getParameter("studentID"));
                response.sendRedirect("ProfileServlet?action=list");
                return;
            }

            List<ProfileBean> profiles;
            if ("search".equals(action)) {
                String keyword = request.getParameter("keyword");
                profiles = searchProfiles(keyword);
                request.setAttribute("keyword", keyword);
            } else {
                profiles = getAllProfiles();
            }

            request.setAttribute("profiles", profiles);
            request.getRequestDispatcher("viewProfiles.jsp").forward(request, response);

        } catch (Exception e) {
            throw new ServletException("Database error: " + e.getMessage(), e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String rawIntro = request.getParameter("bio");
        if (rawIntro == null) {
            rawIntro = request.getParameter("introduction");
        }

        ProfileBean bean = new ProfileBean(
            sanitize(request.getParameter("studentId")),
            sanitize(request.getParameter("name")),
            sanitize(request.getParameter("programme")),
            sanitize(request.getParameter("email")),
            sanitize(request.getParameter("hobbies")),
            sanitize(rawIntro)
        );

        String sql = "INSERT INTO Profile (studentID, name, programme, email, hobbies, introduction) "
                   + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, bean.getStudentID());
            ps.setString(2, bean.getName());
            ps.setString(3, bean.getProgramme());
            ps.setString(4, bean.getEmail());
            ps.setString(5, bean.getHobbies());
            ps.setString(6, bean.getIntroduction());
            ps.executeUpdate();

            request.setAttribute("profile", bean);
            request.setAttribute("userName", bean.getName());
            request.setAttribute("userStudentId", bean.getStudentID());
            request.setAttribute("userProgramme", bean.getProgramme());
            request.setAttribute("userEmail", bean.getEmail());
            request.setAttribute("userHobbies", bean.getHobbies());
            request.setAttribute("userBio", bean.getIntroduction());

            request.getRequestDispatcher("profile.jsp").forward(request, response);

        } catch (Exception e) {
            request.setAttribute("errorMsg", "Failed to save profile: " + e.getMessage());
            request.getRequestDispatcher("index.html").forward(request, response);
        }
    }

    private List<ProfileBean> getAllProfiles() throws SQLException, ClassNotFoundException {
        List<ProfileBean> list = new ArrayList<>();
        String sql = "SELECT * FROM Profile ORDER BY studentID ASC";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(extractBean(rs));
            }
        }
        return list;
    }

    private List<ProfileBean> searchProfiles(String keyword) throws SQLException, ClassNotFoundException {
        List<ProfileBean> list = new ArrayList<>();
        String sql = "SELECT * FROM Profile WHERE studentID LIKE ? OR name LIKE ? ORDER BY studentID ASC";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            String term = "%" + (keyword == null ? "" : keyword.trim()) + "%";
            ps.setString(1, term);
            ps.setString(2, term);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(extractBean(rs));
                }
            }
        }
        return list;
    }

    private void deleteProfile(String studentID) throws SQLException, ClassNotFoundException {
if (studentID == null || studentID.trim().isEmpty()) return;        String sql = "DELETE FROM Profile WHERE studentID = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, studentID.trim());
            ps.executeUpdate();
        }
    }

    private ProfileBean extractBean(ResultSet rs) throws SQLException {
        return new ProfileBean(
            rs.getString("studentID"),
            rs.getString("name"),
            rs.getString("programme"),
            rs.getString("email"),
            rs.getString("hobbies"),
            rs.getString("introduction")
        );
    }
}