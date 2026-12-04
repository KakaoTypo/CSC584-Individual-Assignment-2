<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List, model.ProfileBean"%>
<%
    List<ProfileBean> profiles = (List<ProfileBean>) request.getAttribute("profiles");
    String keyword = (String) request.getAttribute("keyword");
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Stored Profiles</title>
    <link rel="stylesheet" href="style.css">
    <style>
        .wide-container { max-width: 960px; }
        .search-bar { display: flex; gap: 10px; margin-bottom: 20px; }
        .search-bar input { flex: 1; }
        .search-bar button, .btn-link { width: auto; margin-top: 0; padding: 10px 16px; }
        table { width: 100%; border-collapse: collapse; margin-top: 10px; font-size: 0.9rem; }
        th, td { padding: 12px; border-bottom: 1px solid var(--border-color); text-align: left; }
        th { color: var(--accent-cyan); text-transform: uppercase; font-size: 0.78rem; }
        .btn-del { color: #ff5c77; text-decoration: none; font-weight: bold; }
        .btn-del:hover { text-decoration: underline; }
    </style>
</head>
<body>
    <div class="container wide-container">
        <h2>Personnel Database Records</h2>

        <form action="ProfileServlet" method="get" class="search-bar">
            <input type="hidden" name="action" value="search">
            <input type="text" name="keyword" placeholder="Search by Student ID or Name..."
                   value="<%= keyword != null ? keyword : "" %>">
            <button type="submit">Search</button>
            <a href="ProfileServlet?action=list" class="btn-back btn-link" style="margin-top:0;">All</a>
        </form>

        <table>
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Name</th>
                    <th>Programme</th>
                    <th>Email</th>
                    <th>Hobbies</th>
                    <th>Brief</th>
                    <th>Action</th>
                </tr>
            </thead>
            <tbody>
            <% if (profiles != null && !profiles.isEmpty()) {
                   for (ProfileBean p : profiles) { %>
                <tr>
                    <td><%= p.getStudentID() %></td>
                    <td><%= p.getName() %></td>
                    <td><%= p.getProgramme() %></td>
                    <td><%= p.getEmail() %></td>
                    <td><%= p.getHobbies() %></td>
                    <td><%= p.getIntroduction() %></td>
                    <td>
                        <a href="ProfileServlet?action=delete&studentID=<%= p.getStudentID() %>"
                           class="btn-del"
                           onclick="return confirm('Delete record for <%= p.getStudentID() %>?');">Delete</a>
                    </td>
                </tr>
            <%     }
               } else { %>
                <tr>
                    <td colspan="7" style="text-align:center; color:#8892b0;">No records found.</td>
                </tr>
            <% } %>
            </tbody>
        </table>

        <a href="index.html" class="btn-back">&#8592; Add New Profile</a>
    </div>
</body>
</html>