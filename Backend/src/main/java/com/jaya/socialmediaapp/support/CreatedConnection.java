package com.jaya.socialmediaapp.support;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

// create the singleton class for postgresSql Connection
public class CreatedConnection {
    private static final String url = "jdbc:postgresql://localhost:5432/socialmediaapp";
    private static final String username = "postgres";
    private static final String password = "root";
    private static Connection con = null;

    public static Connection getConnection(){
        if(con == null){
            try {
            	Class.forName("org.postgresql.Driver");
                con = DriverManager.getConnection(url,username,password);
                
            }
            catch (SQLException e) {
                System.err.println("SQL Error: " + e.getMessage());
            } catch (ClassNotFoundException e) {
                System.err.println("ClassNotFoundException Error: " + e.getMessage());
			}
        }
        
        return con;
    }
}
