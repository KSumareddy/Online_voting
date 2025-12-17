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

/**
 * Servlet implementation class partyResult
 */
public class partyResult extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public partyResult() {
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

		
		System.out.println("sdsdds");
		Connection connection = null;
		ResultSet resultSet = null;
		Statement  statement = null;
		
		String query = "select count(p_id),p_id from voting_details group by voting_details.p_id";
		System.out.println(query);
		connection = DatabaseConnectivity.getConnection();
		try {
			statement = connection.createStatement();
			resultSet = statement.executeQuery(query);
			
			JSONArray array = new JSONArray();
			
			while(resultSet.next())
			{
				JSONObject jsonObject = new JSONObject();
					System.out.println("hiiiii");
					jsonObject.put("count", resultSet.getString(1));
					jsonObject.put("pid", resultSet.getString(2));
					System.out.println("select symbol from emblem where p_id='"+resultSet.getString(2)+"'");
					statement = connection.createStatement();
					ResultSet rs1 = statement.executeQuery("select symbol from emblem where p_id='"+resultSet.getString(2)+"'");
					
					while(rs1.next())
					{
					jsonObject.put("url", rs1.getString(1));
					}
					
				array.put(jsonObject);
				
				
			}
			JSONObject jsonObject = new JSONObject();
				jsonObject.put("result",array);
				response.getWriter().print(jsonObject);
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (JSONException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
