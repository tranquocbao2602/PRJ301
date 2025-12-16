<%-- 
    Document   : giftcard
    Created on : Dec 16, 2025, 10:51:42 PM
    Author     : tranq
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.*, com.spa.dto.*"%>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
       <%
    UserDTO user = (UserDTO) session.getAttribute("USER");
    String role = user.getRoleID();
    List<GiftCardDTO> list = (List<GiftCardDTO>) request.getAttribute("LIST");
%>

<h2>Gift Cards</h2>

<table border="1">
<tr>
    <th>Code</th>
    <% if (!"USR".equals(role)) { %>
        <th>Balance</th>
    <% } %>
    <th>Status</th>
</tr>

<% for (GiftCardDTO g : list) { %>
<tr>
    <td><%= g.getCode() %></td>
    <% if (!"USR".equals(role)) { %>
        <td><%= g.getCurrentBalance() %></td>
    <% } %>
    <td><%= g.isStatus() ? "Active" : "Inactive" %></td>
</tr>
<% } %>
</table>
    </body>
</html>
