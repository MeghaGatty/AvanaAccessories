/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.avanabeadsandbeyond.dao;
import java.sql.*;
/**
 *
 * @author Megha Gatty
 */
public class ConnectionProvider {
    public static Connection getCon() throws ClassNotFoundException{
    String url = "jdbc:postgresql://localhost:5432/AvanaAccessories";
        String user = "postgres";
        String password = "1234";

        Connection connection = null;

        try {
            // For JDBC 4.0 and later, driver registration is often automatic.
            Class.forName("org.postgresql.Driver"); // Uncomment if explicit registration is needed for older environments

            connection = DriverManager.getConnection(url, user, password);
            if(connection!=null){
                            System.out.println("driver found");

            }
            return connection;
        } catch (SQLException e) {
            System.out.println("no driver");
            return null;
        } }}
    

