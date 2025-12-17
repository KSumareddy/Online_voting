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

import com.utilities.DatabaseConnectivity;

/**
 * Servlet implementation class VdetailsInserting
 */
public class VdetailsInserting extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public VdetailsInserting() {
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
		Connection connection=null;
	
		connection= DatabaseConnectivity.getConnection();
		PrintWriter out=response.getWriter();
		response.setContentType("text/html");
		
		HttpSession hs=request.getSession(false);
		String userId=(String)hs.getAttribute("uname");
		System.out.println("userId==="+userId);
		
		response.setContentType("text/html");
		String partyname = request.getParameter("party");
		System.out.println(" party name is:::" + partyname);
		String constituencyname = request.getParameter("constituency");
		System.out.println("constituency name is:::" + constituencyname);
		String candidat = request.getParameter("cand");
		System.out.println(" candidate cate is:::" + candidat);
		String candname= request.getParameter("candidate");
		System.out.println(" candidate is:::" +candname);
		Statement st1=null;
		ResultSet rs1=null;
		
		String voterIdNumber=null;
		
		
		try 
		{
			
			st1=connection.createStatement();
			String query1="select *  from voting_details where U_ID="+userId+" and cate_id='"+candidat+"'";
			System.out.println("query1=="+query1);
			
			rs1=st1.executeQuery(query1);
			if(rs1.next())
			{
				response.getWriter().print("<html><head><h2 align=center style=color:green>You have already voted for this elections...So you can't vote again...</h2></head></html>");
				RequestDispatcher rd=request.getRequestDispatcher("alreadyvote.html");
				rd.include(request, response);
			}else{
			
			st1=connection.createStatement();
			query1="select VCARD_NUMBER from VOTER_CARD where U_ID="+userId+"";
			System.out.println("query1=="+query1);
			
			rs1=st1.executeQuery(query1);
			if(rs1.next())
			{
				voterIdNumber=rs1.getString(1);
			}
		
			Statement statement = null;
			String query="insert into Voting_Details values(voting_id.nextval,sysdate,'"+constituencyname+"','"+candidat+"','"+partyname+"','"+voterIdNumber+"','"+userId+"','"+candname+"')";
			System.out.println("query is::"+query);
			int i=0;
		
			statement=connection.createStatement();
			i=statement.executeUpdate(query);
			if(i>0)
			{
				System.out.println(".............if..............");
				RequestDispatcher dispatcher = request.getRequestDispatcher("voteComplete.html");
				dispatcher.forward(request, response);	
			}
			else {
				response.getWriter().print("vote fail");
				RequestDispatcher dispatcher = request
						.getRequestDispatcher("home.html");
				dispatcher.include(request, response);
			}
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}



	}

}
