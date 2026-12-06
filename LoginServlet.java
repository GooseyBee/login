//package com.codechobo;

import java.io.IOException;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

// 2. URL맵핑
@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet { // 1. HttpServlet상속
	// doGet()이나 doPost()를 작성
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		System.out.println("Servlet 실행됨");
		/* 
		 * login.html 에서 입력받은 정보를 서블릿으로 보낸다.
		 * 서블릿에서 입력받은 정보가 있는지 확인하고 있으면 jsp로 보내고 없으면 다시 html로 간다. 
		*/
		
		// 1. 넘겨받은 데이터를 읽어온다.
		String id = request.getParameter("username");
		String pwd = request.getParameter("password");
		
		// id 기억 checkbox 값 읽어오기
		String rememberID = request.getParameter("rememberID");

		if ( id.isEmpty() || pwd.isEmpty() ) { // ID 또는 pwd 중 하나라도 비어있으면 에러메세지 뜨게하
			response.sendRedirect("/Login/login.jsp?error=empty");
		}
		else if ( "asdf".equals(id) && "1234".equals(pwd) )  // 입력한 ID와 PWD가 모두 일치하는지 확인
		{
			if ( rememberID != null ) {
				Cookie cookie = new Cookie("savedID", id);  // 쿠키 객체 생성
				cookie.setMaxAge(60*60*24); // 유효기간 설정 (초)
				response.addCookie(cookie); // 쿠키를 응답에 추가
		    } else {
		    	Cookie cookie = new Cookie("savedID", id); // 변경할 쿠키와 같은 이름의 쿠키생성
		    	cookie.setMaxAge(0); // 쿠키 삭제 (유효기간을0으로설정)
		    	response.addCookie(cookie); // 응답에쿠키추가
		    }
			// 전달할 목적 지정 - info.jsp
			RequestDispatcher rd = request.getRequestDispatcher("/info.jsp");
			// 기존 요청과 응답을 목적지에 전달
			rd.forward(request, response);
		} else 	
			response.sendRedirect("/Login/login.jsp?error=invalid");

}

protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

	// POST요청이 GET요청과 동일하게 처리되는 경우.
	// doPost()를 작성하는 대신, doGet()을 호출한다.
	
	doGet(request, response);
	
	}

}
