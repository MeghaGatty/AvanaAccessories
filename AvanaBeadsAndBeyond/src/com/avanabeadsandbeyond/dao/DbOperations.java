/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.avanabeadsandbeyond.dao;

import javax.swing.JOptionPane;
import java.sql.*;

/**
 *
 * @author Megha Gatty
 */
public class DbOperations {
    public static void setDataOrDelete(String query, String message){
    try{
    Connection con = ConnectionProvider.getCon();
    Statement st = con.createStatement();
    st.executeQuery(query);
    if(!message.equals("")){
      JOptionPane.showMessageDialog(null, message); 
    }
    
    }
    catch(Exception e){
    JOptionPane.showMessageDialog(null, e, "Message", 0);}}
    
}
