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
import javax.servlet.http.HttpSession;

import com.utilities.*;
/**
 * Servlet implementation class DataInsert
 */
public class DataInsert extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public DataInsert() {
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
		String firstname = request.getParameter("fname");
		System.out.println(" firstname is:::" + firstname);
		String lastname = request.getParameter("lname");
		System.out.println(" lastname is:::" + lastname);
		String gender = request.getParameter("gen");
		System.out.println(" gender is:::" + gender);
		String date= request.getParameter("date");
		System.out.println(" date is:::" + date);
		String username=request.getParameter("uname");
		System.out.println(" username is:::" + username);
		String password=request.getParameter("pwd");
		System.out.println(" password is:::" + password);
		String email = request.getParameter("email");
		System.out.println(" email is:::" + email);
		String phonenumber = request.getParameter("phn");
		System.out.println(" phone number is:::" + phonenumber);
		String address = request.getParameter("address");
		System.out.println(" address is:::" + address);
		String secans = request.getParameter("sec");
		System.out.println(" sec que is:::" + secans);
		String secq = request.getParameter("secq");
		System.out.println(" sec que is:::" + secq);
		String city = request.getParameter("city");
		System.out.println(" sec que is:::" + city);
		int cid=Integer.parseInt(city);
		System.out.println(cid);
		
		
		Connection connection=null;
		Statement statement = null;
		
		String query="insert into users values(userid.nextval,'"+firstname+"','"+lastname+"','"+gender+"','"+date+"','"+username+"','"+password+"','"+email+"','"+phonenumber+"','"+address+"','"+secans+"',sysdate,"+cid+",'"+secq+"')";
		System.out.println("query is::"+query);
		int i=0;
		connection= DatabaseConnectivity.getConnection();
		try {
			statement=connection.createStatement();
			i=statement.executeUpdate(query);
			if(i>0)
			{
				statement=connection.createStatement();
				ResultSet rs = statement.executeQuery("select userid.currval from dual");
				if(rs.next())
				{
				System.out.println(".............if..............");
				HttpSession ss=request.getSession(true);
				ss.setAttribute("uid", rs.getString(1));
				RequestDispatcher dispatcher = request.getRequestDispatcher("votingnumber.html");
				dispatcher.forward(request, response);	
				}
			}
			else {
				response.getWriter().print("registration fail");
				RequestDispatcher dispatcher = request
						.getRequestDispatcher("reg_form.html");
				dispatcher.include(request, response);
			}

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		finally
		{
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
