package com.Controller;

import java.io.IOException;

import com.DAO.AtmInterfaceImplemenatation;
import com.Model.LoginModel;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class login extends HttpServlet {
	private static final long serialVersionUID = 1L;
   
    public login() {
        super();
        // TODO Auto-generated constructor stub
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		System.out.println("Do post");
		int Account_Number = Integer.parseInt(request.getParameter("Account_number"));
		int Pin = Integer.parseInt(request.getParameter("Pin"));
		LoginModel l1 = new LoginModel();
		l1.setAccount_Number(Account_Number);
		l1.setPin(Pin);
//		UserInsert u1 = new UserInsert();
		AtmInterfaceImplemenatation A1 = new AtmInterfaceImplemenatation();
		boolean status = A1.checkLogin(l1);
//		u1.checkLogin(l1);
		HttpSession session = request.getSession();
		session.setAttribute("Account_Number",l1.getAccount_Number());
		session.setAttribute("FirstName",l1.getFirstName());
		session.setAttribute("LastName",l1.getLastName());
		session.setAttribute("Mail",l1.getMail());
		session.setAttribute("Mobile",l1.getMobile());
		session.setAttribute("Balance", l1.getBalance());
		
		if(status) {
			RequestDispatcher rd = request.getRequestDispatcher("HomePage1.jsp");
			rd.forward(request, response);
		}
		else {
			RequestDispatcher rd = request.getRequestDispatcher("Register.jsp");
			rd.forward(request, response);
		}
		
		
//		doGet(request, response);
	}

}
