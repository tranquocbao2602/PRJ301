<%-- 
    Document   : giftcard-admin
    Created on : Dec 16, 2025, 11:01:39 PM
    Author     : tranq
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
       <h2>Gift Card Management</h2>

<a href="createGiftCard.jsp">Create New</a>

<table border="1">
<tr>
    <th>Code</th>
    <th>Balance</th>
    <th>Status</th>
    <th>Action</th>
</tr>

<c:forEach var="g" items="${LIST}">
<tr>
    <td>${g.code}</td>
    <td>${g.currentBalance}</td>
    <td>${g.status}</td>
    <td>
        <a href="MainController?action=DeactivateGiftCard&id=${g.giftCardID}">Deactivate</a>
    </td>
</tr>
</c:forEach>
</table>

    </body>
</html>
