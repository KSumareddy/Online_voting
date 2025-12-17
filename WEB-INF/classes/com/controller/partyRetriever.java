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

import com.utilities.DatabaseConnectivity;

/**
 * Servlet implementation class partyRetriever
 */
public class partyRetriever extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public partyRetriever() {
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
		
			if(action.equalsIgnoreCase("party1"))
			{
					try {
						getParty1(request, response);
					} catch (SQLException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
			}
		
	}
		
	
	protected void getParty1(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException, SQLException {
		// TODO Auto-generated method stub
		Connection con=DatabaseConnectivity.getConnection();
		Statement st = con.createStatement();
        String query="select * from PARTYDETAILS";
		ResultSet rs =st.executeQuery(query);	
		JSONArray arr=new JSONArray();
		JSONObject mainobj=null;
		while(rs.next())
		{
			try{
			JSONObject obj=new JSONObject();
			
				obj.put("partyid", rs.getString(1));
				obj.put("partyname", rs.getString(2));

				arr.put(obj);

			} catch (JSONException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
		}
		try{
		mainobj=new JSONObject();
		mainobj.put("party1", arr);
		PrintWriter out=response.getWriter();
		out.print(mainobj);
		}catch (JSONException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		

	}
	}

	
	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
	}

}
