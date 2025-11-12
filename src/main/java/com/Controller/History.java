package com.Controller;

import java.io.IOException;
import java.util.List;

import com.DAO.AtmInterfaceImplemenatation;
import com.Model.HistoryModel;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/History")
public class History extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public History() {
        super();
        // TODO Auto-generated constructor stub
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
		HttpSession session = request.getSession(false);
		AtmInterfaceImplemenatation A1 = new AtmInterfaceImplemenatation();
		HistoryModel hm1 = new HistoryModel();
		hm1.setAccount_Number(Integer.parseInt(session.getAttribute("Account_Number").toString()));
		
	
		List<HistoryModel> list = A1.History(hm1);
		request.setAttribute("history", list);
		RequestDispatcher rd = request.getRequestDispatcher("HomePage1.jsp");
        rd.forward(request, response);
	
		
		doGet(request, response);
	}

}
