package com.Controller;

import java.io.IOException;

import com.DAO.AtmInterfaceImplemenatation;
import com.Model.PinChangeModel;
import com.Model.TransactionModel;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/Transaction")
public class Transaction extends HttpServlet {
	private static final long serialVersionUID = 1L;
   
    public Transaction() {
        super();
        // TODO Auto-generated constructor stub
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String act = request.getParameter("action");
		HttpSession session = request.getSession(false);
		AtmInterfaceImplemenatation A1 = new AtmInterfaceImplemenatation();
		TransactionModel t1 = new TransactionModel();
		int Account_Number = Integer.parseInt(session.getAttribute("Account_Number").toString());
		t1.setAccount_Number(Account_Number);
		int amount =0;
		
	    if("deposit".equals(act)) {
	    	    amount = Integer.parseInt(request.getParameter("amount"));
	    	    t1.setAmount(amount);
	    	    A1.depositMethod(t1);

	    	    session.setAttribute("Balance", t1.getBalance());

	    	    request.setAttribute("openDiv", "depositDiv");   // ✅ Tell JSP which div to open
	    	    request.setAttribute("message", "Deposit Successful: ₹" + amount);

	    	    RequestDispatcher rd = request.getRequestDispatcher("HomePage1.jsp");
	    	    rd.forward(request, response);
	    	    return;
	    
	    }
	    else if("withdraw".equals(act)) {
	    	amount = Integer.parseInt(request.getParameter("amount"));
	        t1.setAmount(amount);
	        A1.withdrawMethod(t1);

	        session.setAttribute("Balance", t1.getBalance());

	        request.setAttribute("openDiv", "withdrawDiv");  // ✅
	        request.setAttribute("message", "Withdraw Successful: ₹" + amount);

	        RequestDispatcher rd = request.getRequestDispatcher("HomePage1.jsp");
	        rd.forward(request, response);
	        return;

	    }
	    else if("pinchange".equals(act)) {
	    	Account_Number = Integer.parseInt(session.getAttribute("Account_Number").toString());
	        int oldPin = Integer.parseInt(request.getParameter("oldPin"));
	        int newPin = Integer.parseInt(request.getParameter("newPin"));

	        PinChangeModel pc1 = new PinChangeModel();
	        pc1.setOldPin(oldPin);
	        pc1.setAccount_Number(Account_Number);
	        pc1.setNewPin(newPin);
	        A1.ChangePin(pc1);

	        request.setAttribute("openDiv", "changePinDiv");  // ✅
	        request.setAttribute("message", "PIN Changed Successfully");

	        RequestDispatcher rd = request.getRequestDispatcher("HomePage1.jsp");
	        rd.forward(request, response);
	        return;
	    }
	

		
		doGet(request, response);
	}

}
