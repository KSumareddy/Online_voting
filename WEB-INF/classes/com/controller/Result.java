package com.controller;

import gvjava.org.json.JSONArray;
import gvjava.org.json.JSONException;
import gvjava.org.json.JSONObject;

import java.io.IOException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.utilities.DatabaseConnectivity;

public class Result extends HttpServlet 
{
	private static final long serialVersionUID = 1L;
       
    public Result() 
    {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
	{
		doPost(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		String constId=request.getParameter("cid");
		System.out.println("constId"+constId);

		String cand=request.getParameter("cand");
		System.out.println("constId"+cand);
		
		Connection connection = null;
		ResultSet resultSet = null;
		Statement  statement = null;
		
		String query = "select count(*),candi_id from voting_details where consti_id='"+constId+"' and cate_id='"+cand+"' group by  voting_details.candi_id";
		System.out.println(query);
		connection = DatabaseConnectivity.getConnection();
		try {
			statement = connection.createStatement();
			resultSet = statement.executeQuery(query);
			
			JSONArray array = new JSONArray();
			while(resultSet.next())
			{
				JSONObject jsonObject = new JSONObject();
				try {
					jsonObject.put("count", resultSet.getString(1));
					jsonObject.put("candiid", resultSet.getString(2));
					
					statement=connection.createStatement();
					ResultSet rs1 = statement.executeQuery("select symbol from emblem where p_id=(select p_id from elections where candi_id='"+resultSet.getString(2)+"')");
					System.out.println("select symbol from emblem where p_id=(select p_id from elections where candi_id='"+resultSet.getString(2)+"')");
					if(rs1.next())
					jsonObject.put("url", rs1.getString(1));
					
					statement=connection.createStatement();
					rs1 = statement.executeQuery("select * from candi_details where candi_id='"+resultSet.getString(2)+"'");
					if(rs1.next())
					{
						jsonObject.put("cname", rs1.getString(2));
					}
					
				} catch (JSONException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				array.put(jsonObject);
				
				
			}
			JSONObject jsonObject = new JSONObject();
			try {
				jsonObject.put("result",array);
				response.getWriter().print(jsonObject);
			} catch (JSONException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
	}

}
