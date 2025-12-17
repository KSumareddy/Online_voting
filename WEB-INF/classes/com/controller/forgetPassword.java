package com.controller;

import java.io.IOException;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.utilities.*;
/**
 * Servlet implementation class forgetPassword
 */
public class forgetPassword extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public forgetPassword() {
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
		
		
		String username = request.getParameter("username");
		System.out.println(" Securityquestion is:::" + username);
		String secans = request.getParameter("sans");
		System.out.println(" Securityanswer is:::" +secans);
		
		Connection connection = null;
		Statement statement = null;
		ResultSet resultSet = null;
		
		String query = "select password from users where uname='"+username+"' and security_ans='"+secans+"'";
		
		System.out.println("query is::"+query);

		connection = DatabaseConnectivity.getConnection();
		
		try {
			statement = connection.createStatement();
			resultSet= statement.executeQuery(query);
			System.out.println("executed");
			
			if(resultSet.next())
			{
				String password=resultSet.getString(1);
				System.out.println(password);
				response.getWriter().print("<html><head><h2>your passwword is::</h2></head></html>"+resultSet.getString(1));
			
				RequestDispatcher dispatcher = request.getRequestDispatcher("home.html");
				dispatcher.include(request, response);
				
			}
			else
			{
				response.getWriter().print("invalid credentilas");
				RequestDispatcher dispatcher = request.getRequestDispatcher("forgetpossword.html");
				dispatcher.include(request, response);				
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		finally
		{
			try {
				resultSet.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			try {
				statement.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			try {
				connection.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}


	}


