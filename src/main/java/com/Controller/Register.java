package com.Controller;

import java.io.IOException;

import com.DAO.AtmInterfaceImplemenatation;
import com.Model.RegisterModel;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class Register extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public Register() {
        super();
        // TODO Auto-generated constructor stub
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		System.out.println("DO post");
		//getParameters from ui
		String FirstName = request.getParameter("FirstName");
		String LastName = request.getParameter("LastName");
		String Mail = request.getParameter("Mail");
		Long Mobile = Long.parseLong(request.getParameter("Mobile"));
		int Pin = Integer.parseInt(request.getParameter("Pin"));
		//set to model
		RegisterModel r1 = new RegisterModel();
		r1.setFirstName(FirstName);
		r1.setLastName(LastName);
		r1.setMail(Mail);
		r1.setMobile(Mobile);
		r1.setPin(Pin);
		//inserting in table

		AtmInterfaceImplemenatation a1 = new AtmInterfaceImplemenatation();
		a1.insertUser(r1);
		


		request.setAttribute("Account_Number",r1.getAccount_Number());


		RequestDispatcher rd = request.getRequestDispatcher("RegisterSuccess.jsp");
		rd.forward(request, response);
		
//		doGet(request, response);
	}

}
