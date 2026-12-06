<%@ page contentType="text/html;charset=utf-8"%>
<%@ page import="java.net.URLDecoder" %>
<%
	String error = request.getParameter("error"); // 에러 정보 읽기
	Cookie[] cookies = request.getCookies(); // 쿠키읽기
	
	String rememberedID = "";
	
	if( cookies != null ) { // 쿠키가 null이 아닐때만 실
		for(Cookie cookie : cookies) { // 쿠키 하나씩 읽
			String name = cookie.getName();
			String value = cookie.getValue();
			
			if( name.equals("savedID") ) { // ID 기억 체크박스로 저장한 쿠키인지 확
				rememberedID = value;
			}
		}
	}
%>
<!DOCTYPE html>
<html lang="en">
<head>
</head>
<body>
<form action="/Login/LoginServlet" method="post">
	<label for="username">ID</label>
	<input type="text" id="username" name="username" placeholder="Enter your ID" value="<%= rememberedID %>">
	<br />
	<label for="password">Password</label>
	<input type="text" id="password" name="password" placeholder="Enter your password">
	<br />
	<input type="checkbox" id="rememberID" name="rememberID" checked />
    <label for="rememberID">ID 기억</label>
    <% if ( error != null && error.equals("invalid") ) { %>
    <p>ID 또는 PWD가 불일치합니다.</p>
    <% } else if ( error.equals("empty")) { %>
    <p>ID와 PWD를 입력해주세요.</p>
	<% } %>
	<button type="submit">Login</button>
</form>
</body>
</html>