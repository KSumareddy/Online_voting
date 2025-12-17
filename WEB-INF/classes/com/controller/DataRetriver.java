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
 * Servlet implementation class DataRetriver
 */
public class DataRetriver extends HttpServlet {
	private static final long serialVersionUID = 1L;

    /**
     * Default constructor. 
     */
    public DataRetriver() {
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String action=request.getParameter("action");
		System.out.println(action);
		if(action.equalsIgnoreCase("country"))
		{
		try {
			getCountries(request, response);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		}
		else if(action.equalsIgnoreCase("state"))
		{
		try {
			getState(request, response);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		}

		else if(action.equalsIgnoreCase("city"))
		{
		try {
			getCity(request, response);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		}
		else if(action.equalsIgnoreCase("sec_que"))
		{
		try {
			getSecurity(request, response);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		}

	}

	/**
	 * @throws SQLException 
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void getCountries(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException, SQLException {
		// TODO Auto-generated method stub
		Connection con=DatabaseConnectivity.getConnection();
		Statement st = con.createStatement();
        String query="select * from country";
		ResultSet rs =st.executeQuery(query);	

		
		JSONArray arr=new JSONArray();
		JSONObject mainobj=null;
		while(rs.next())
{
	try {
		JSONObject obj=new JSONObject();
		obj.put("countryid", rs.getString(1));
		obj.put("countryname", rs.getString(2));

		arr.put(obj);
	
	} catch (JSONException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
}
	try {
		
		mainobj=new JSONObject();
		mainobj.put("country", arr);
		PrintWriter out=response.getWriter();
		out.print(mainobj);



	} catch (JSONException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
	finally
	{
		rs.close();
		st.close();
		rs.close();
	}	
		
		
		
		
	}
	
	//paste here

	protected void getState(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException, SQLException {
		// TODO Auto-generated method stub
		
		System.out.println("Entered into getState................. ");
		
		String country=request.getParameter("countryId");
		System.out.println("country=="+country);
		
		
		Connection con=DatabaseConnectivity.getConnection();
		Statement st = con.createStatement();
        String query="select * from state where COUN_ID="+country+" ";
		ResultSet rs =st.executeQuery(query);	

		
		JSONArray arr=new JSONArray();
		JSONObject mainobj=null;
		while(rs.next())
{
	try {
		JSONObject obj=new JSONObject();
		obj.put("stateid", rs.getString(1));
		obj.put("statename", rs.getString(2));

		arr.put(obj);
	
	} catch (JSONException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
}
	try {
		
		mainobj=new JSONObject();
		mainobj.put("state", arr);
		PrintWriter out=response.getWriter();
		out.print(mainobj);



	} catch (JSONException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
	finally
	{
		rs.close();
		st.close();
		con.close();
		
	}
	
		
		
		
		
		
	}
	protected void getCity(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException, SQLException {
		// TODO Auto-generated method stub
        System.out.println("Entered into getState................. ");
		String state=request.getParameter("stateid");
		System.out.println("state=="+state);
		
		Connection con=DatabaseConnectivity.getConnection();
		Statement st = con.createStatement();
        String query="select * from city where STATE_ID="+state+"";
		ResultSet rs =st.executeQuery(query);	

		
		JSONArray arr=new JSONArray();
		JSONObject mainobj=null;
		while(rs.next())
{
	try {
		JSONObject obj=new JSONObject();
		obj.put("cityid", rs.getString(1));
		obj.put("cityname", rs.getString(2));

		arr.put(obj);
	
	} catch (JSONException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
}
	try {
		
		mainobj=new JSONObject();
		mainobj.put("city", arr);
		PrintWriter out=response.getWriter();
		out.print(mainobj);



	} catch (JSONException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	finally
	{
		rs.close();
		st.close();
		con.close();
		
	}
		
		
		
		
		
	}
	protected void getSecurity(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException, SQLException {
		// TODO Auto-generated method stub
		Connection con=DatabaseConnectivity.getConnection();
		Statement st = con.createStatement();
        String query="select * from sec_que";
		ResultSet rs =st.executeQuery(query);	

		
		JSONArray arr=new JSONArray();
		JSONObject mainobj=null;
		while(rs.next())
{
	try {
		JSONObject obj=new JSONObject();
		obj.put("secquetion", rs.getString(1));
		//obj.put("statename", rs.getString(2));

		arr.put(obj);
	
	} catch (JSONException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
}
	try {
		
		mainobj=new JSONObject();
		mainobj.put("security", arr);
		PrintWriter out=response.getWriter();
		out.print(mainobj);



	} catch (JSONException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
	finally
	{
		rs.close();
		st.close();
		con.close();
		
	}	
		
		
		
		
	}

	

	
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stubw
	}

}
