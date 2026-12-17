package com.banking.database;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;

import java.sql.SQLException;

//the db connection class
// opens a connection to the database using settings in db.properties


public class DBConnection {
	
	
    // reads db.properties and returns a new connection to mysql database
    public static Connection getConn() throws SQLException {
    	
    	
    	
    	//used to read db.properties
    	Properties p = new Properties();
    	
    	
    	 try {
    		 
    		 
             // find db.properties in resources folder
             InputStream in = DBConnection.class.getClassLoader().getResourceAsStream("db.properties");
             
             // load the settings from the file
             p.load(in);
             
             
             // close the file
             in.close();
             
         } catch (Exception e) {
        	 
        	 
             // if the file is missing or can't be read, report it
             throw new SQLException("Could not read db.properties: " + e.getMessage());
             
             
             
         }

         // the database address, username, password from db.properties
         String url = p.getProperty("db.url");
         String u = p.getProperty("db.username");
         String pw = p.getProperty("db.password");

        
    	
    	
		// connect to mysql, return the connection
		return DriverManager.getConnection(url, u, pw);
		
		
		

}
    
}