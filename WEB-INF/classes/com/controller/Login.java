package com.controller;

import java.io.IOException;


import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.utilities.*;

/**
 * Servlet implementation class Login
 */
public class Login extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Login() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doPost(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		System.out.println("Loginnnnnnnnnnnnnnnnnnnnnnnnnnnn");
		
		
		String username=request.getParameter("userid");
		System.out.println(username);
		String password=request.getParameter("pwd");
		
		System.out.println(password);
		Connection con=null;
		Statement st=null;
		ResultSet rs=null;
		PrintWriter out=response.getWriter();
		con=DatabaseConnectivity.getConnection();
		System.out.println("connection established");
		String query="select uname,u_id,EMAIL from users where uname='"+username+"' and password='"+password+"'";
		System.out.println(query);
		try {
			st=con.createStatement();
			System.out.println("statement  created");
			rs=st.executeQuery(query);
			if(rs.next())
			{ 
			
				HttpSession obj=request.getSession(true);
			    obj.setAttribute("uname",rs.getString(2));
				HttpSession obj1=request.getSession(true);
			    obj1.setAttribute("uemail",rs.getString("EMAIL"));
			    System.out.println("2222222======="+rs.getString(2));
			    
			    
			    response.setContentType("text/html");
				out.print("<html><h2 style=color:green>login success</h2></html>");	
				RequestDispatcher rd=request.getRequestDispatcher("alreadyvote.html");
				rd.include(request, response);
			}
			else
			{
				
				out.print("login failed");		
						
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		finally
		{
			try {
				rs.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			try {
				st.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			try {
				con.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}

	}

}
