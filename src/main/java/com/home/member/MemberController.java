package com.home.member;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("*.mem")
public class MemberController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       

    public MemberController() {
        super();
    }


	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		String RequestURI = request.getRequestURI();
		String contextPath = request.getContextPath();
		String command = RequestURI.substring(contextPath.length());
		
		MemberService memberService = new MemberService();
		String nextPage = null;
		
		switch (command) {
		case "/signup.mem":
//			nextPage = "view/member/signup_form.jsp";
			nextPage = generateView("signup_form");
			break;
			
		case "/signup_confirm.mem":
			
			int resultForSignUp = memberService.signupConfirm(request, response);
			
			if (resultForSignUp == 1) {
				nextPage = generateView("signup_ok");
			} else {
				nextPage = generateView("signup_ng");
			}
			
			break;
			
		case "/signin.mem":
			nextPage = generateView("signin_form");
			
			break;
			
		case "/signin_confirm.mem":
			
			int resultForSignIn = memberService.signinConfirm(request, response);
			
			if (resultForSignIn == MemberService.SIGN_IN_OK) {
				nextPage = generateView("signin_ok");
			} else {
				nextPage = generateView("sigin_ng");
			}
			break;
			
		case "/signout.mem":
			
			memberService.signoutConfirm(request, response);
			nextPage = "/";
			
			break;
			
		}
		
		RequestDispatcher requestDispatcher = request.getRequestDispatcher(nextPage);
		requestDispatcher.forward(request, response);
		
	}


	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		doGet(request, response);
	}
	
	private String generateView(String viewName) {
		
		String view = "view/member/" + viewName + ".jsp";
		
		return view;
	}

}
