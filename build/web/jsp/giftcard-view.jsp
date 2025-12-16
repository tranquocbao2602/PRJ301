<%-- 
    Document   : giftcard-view
    Created on : Dec 16, 2025, 11:00:59 PM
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
        <h2>Available Gift Cards</h2>

<table border="1">
    <tr>
        <th>Code</th>
        <th>Balance</th>
        <th>Expiry</th>
    </tr>

    <c:forEach var="g" items="${LIST}">
        <tr>
            <td>${g.code}</td>
            <td>${g.currentBalance}</td>
            <td>${g.expiryDate}</td>
        </tr>
    </c:forEach>
</table>
    </body>
</html>
