package com.controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.utilities.DatabaseConnectivity;

/**
 * Servlet implementation class VoterIdInsert
 */
public class VoterIdInsert extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public VoterIdInsert() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doPost(request,response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.setContentType("text/html");
		String cardnumber = request.getParameter("text");
		System.out.println(" voteid is:::" + cardnumber);
		Connection connection=null;
		Statement statement = null;
		
		HttpSession ss=request.getSession(false);
		String uid=(String) ss.getAttribute("uid");
		
		String query="insert into voter_card values('"+cardnumber+"','"+uid+"')";
		System.out.println("query is::"+query);
		int i=0;
		connection= DatabaseConnectivity.getConnection();
		try {
			statement=connection.createStatement();
			i=statement.executeUpdate(query);
			if(i>0)
			{
				System.out.println(".............if..............");
				RequestDispatcher dispatcher = request.getRequestDispatcher("success.html");
				dispatcher.forward(request, response);	
			}
			else {
				response.getWriter().print("invalid voter id");
				RequestDispatcher dispatcher = request.getRequestDispatcher("home.html");
				dispatcher.include(request, response);
			}

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
