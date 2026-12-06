//package com.codechobo;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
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

		// 2. 작업(DB에서 id, pwd확인)
		// HTML에서 username과 password 입력이 되었다면 info.jsp로 보낸다
		if ( !id.isEmpty() && !pwd.isEmpty() )
		{
			// 전달할 목적 지정 - info.jsp
			RequestDispatcher rd = request.getRequestDispatcher("/info.jsp");
			// 기존 요청과 응답을 목적지에 전달
			rd.forward(request, response);
		} else 	
			// 입력이 안되었으면 login.html로 redirect
			response.sendRedirect("/Login/login.html");

}

protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

	// POST요청이 GET요청과 동일하게 처리되는 경우.
	// doPost()를 작성하는 대신, doGet()을 호출한다.
	
	doGet(request, response);
	
	}

}
