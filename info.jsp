<%@ page contentType="text/html;charset=utf-8"%>
<%@ page import="java.net.URLDecoder" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Login</title>
</head>
    
    <body>
    <p>id: <%= request.getParameter("username") %></p>
    <p>pwd: <%= request.getParameter("password") %></p>
    </body>
    </html>