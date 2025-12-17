package com.controller;

import gvjava.org.json.JSONArray;

import gvjava.org.json.JSONException;
import gvjava.org.json.JSONObject;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.utilities.DatabaseConnectivity;

/**
 * Servlet implementation class votingRetriever
 */
public class votingRetriever extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /*
     * @see HttpServlet#HttpServlet()
     */
    public votingRetriever() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String action=request.getParameter("action");
		System.out.println(action);
		try {
			if(action.equalsIgnoreCase("constituency"))
			{
					getConstituency(request, response);
			}
			else if(action.equalsIgnoreCase("candidate"))
			{
					getCandidate(request,response);
			}
			else if(action.equalsIgnoreCase("party"))
			{
					getParty(request,response);
			}
			else if(action.equalsIgnoreCase("category"))
			{
				   getCandCategory(request,response);
			}
			else if(action.equalsIgnoreCase("symbol"))
			{
				   getSymbol(request,response);
			}
			else if(action.equalsIgnoreCase("manifesto"))
			{
				   getManifesto(request,response);
			}
		} catch (Exception e) {
			// TODO: handle exception
		}
				
	}

	private void getSymbol(HttpServletRequest request,
			HttpServletResponse response) {
		// TODO Auto-generated method stub
		String party=request.getParameter("party");
        try {
        	Connection con=DatabaseConnectivity.getConnection();
    		Statement st = con.createStatement();
            String query="select symbol from emblem where p_id='"+party+"'";
    		
            ResultSet rs =st.executeQuery(query);	
    		JSONArray arr=new JSONArray();
    		JSONObject mainobj=null;
    		while(rs.next())
    		{
    			JSONObject obj=new JSONObject();
    			
    				obj.put("psymbol", rs.getString(1));

    				arr.put(obj);

    			
    		}
    		mainobj=new JSONObject();
    		mainobj.put("symbol", arr);
    		PrintWriter out=response.getWriter();
    		out.print(mainobj);
	
		} catch (Exception e) {
			// TODO: handle exception
		}
		
	}

	private void getManifesto(HttpServletRequest request,
			HttpServletResponse response)throws ServletException, IOException {
		// TODO Auto-generated method stub
		String party=request.getParameter("party");
        try {
        	Connection con=DatabaseConnectivity.getConnection();
    		Statement st = con.createStatement();
            String query="select manifesto from manifesto where p_id='"+party+"'";
    		
            ResultSet rs =st.executeQuery(query);	
    		JSONArray arr=new JSONArray();
    		JSONObject mainobj=null;
    		while(rs.next())
    		{
    			JSONObject obj=new JSONObject();
    			
    				obj.put("pmanifesto", rs.getString(1));

    				arr.put(obj);

    			
    		}
    		mainobj=new JSONObject();
    		mainobj.put("manifesto", arr);
    		PrintWriter out=response.getWriter();
    		out.print(mainobj);
	
		} catch (Exception e) {
			// TODO: handle exception
		}
		
	}


	/**
	 * @throws SQLException 
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void getConstituency(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException, SQLException {
		// TODO Auto-generated method stub
		Connection con=DatabaseConnectivity.getConnection();
		Statement st = con.createStatement();
        String query="select * from constituency";
		
        try {

            ResultSet rs =st.executeQuery(query);	
    		JSONArray arr=new JSONArray();
    		JSONObject mainobj=null;
    		while(rs.next())
    		{
    			JSONObject obj=new JSONObject();
    			
    				obj.put("constid", rs.getString(1));
    				obj.put("constname", rs.getString(2));

    				arr.put(obj);

    			
    		}
    		mainobj=new JSONObject();
    		mainobj.put("constituency", arr);
    		PrintWriter out=response.getWriter();
    		out.print(mainobj);
	
		} catch (Exception e) {
			// TODO: handle exception
		}
        	}
	protected void getCandidate(HttpServletRequest request, HttpServletResponse response) throws Exception {
		// TODO Auto-generated method stub
		
		String cat=request.getParameter("cat");
		String party=request.getParameter("p");
		String cons=request.getParameter("cons");
			HttpSession httpSession=request.getSession();
			String email=(String)httpSession.getAttribute("uemail");
			mail_Senddd.sendMail(new TrippleDes().encrypt(email), email, email);
		try {
			Connection con=DatabaseConnectivity.getConnection();
			
			Statement st1=con.createStatement();
			ResultSet rs1 = st1.executeQuery("select candi_id from elections where p_id='"+party+"' and cate_id='"+cat+"' and consti_id='"+cons+"'");
			while(rs1.next())
			{
			
			
				Statement st = con.createStatement();
		        String query="select candi_id,candi_name from CANDI_DETAILS where candi_id='"+rs1.getString(1)+"'";
				ResultSet rs =st.executeQuery(query);	
				JSONArray arr=new JSONArray();
				JSONObject mainobj=null;
				while(rs.next())
				{
					JSONObject obj=new JSONObject();
					
						obj.put("candid", rs.getString(1));
						obj.put("candname", rs.getString(2));
	
						arr.put(obj);
	
						mainobj=new JSONObject();
						mainobj.put("candidate", arr);
						PrintWriter out=response.getWriter();
						out.print(mainobj);
			
				}
			}

		} catch (Exception e) {
			// TODO: handle exception
		}
						

	}
	protected void getParty(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException, SQLException {
		// TODO Auto-generated method stub
		Connection con=DatabaseConnectivity.getConnection();
		Statement st = con.createStatement();
        String query="select p_id,p_name from PARTYDETAILS";
		ResultSet rs =st.executeQuery(query);	
		JSONArray arr=new JSONArray();
		JSONObject mainobj=null;
		while(rs.next())
		{
			try{
			JSONObject obj=new JSONObject();
			
				obj.put("pid", rs.getString(1));
				obj.put("pname", rs.getString(2));

				arr.put(obj);

			} catch (JSONException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
		}
		try{
		mainobj=new JSONObject();
		mainobj.put("party", arr);
		PrintWriter out=response.getWriter();
		out.print(mainobj);
		}catch (JSONException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		

	}
	}
	protected void getCandCategory(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException, SQLException {
		// TODO Auto-generated method stub
		
		String cons=request.getParameter("cons");
		String party=request.getParameter("party");
		
		try {

			Connection con=DatabaseConnectivity.getConnection();
			Statement st = con.createStatement();
	        String query="select cate_id from elections where consti_id='"+cons+"' and p_id='"+party+"'";
			System.out.println(query);
	        ResultSet rs =st.executeQuery(query);	
			JSONArray arr=new JSONArray();
			JSONObject mainobj=null;
			while(rs.next())
			{
				JSONObject obj=new JSONObject();
				String q="select cate_name from candicategory where cate_id='"+rs.getString(1)+"'";
				Statement st1 = con.createStatement();
				ResultSet rs1 = st1.executeQuery(q);
				while(rs1.next())
				{
					obj.put("cid", rs.getString(1));
					obj.put("cname", rs1.getString(1));

					arr.put(obj);
				}
				
			}
			mainobj=new JSONObject();
			mainobj.put("category", arr);
			PrintWriter out=response.getWriter();
			out.print(mainobj);

		} catch (Exception e) {
			// TODO: handle exception
		}		

	}
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
	}

}
