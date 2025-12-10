/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.avanabeadsandbeyond.dao;
import javax.swing.JOptionPane;
/**
 *
 * @author Megha Gatty
 */
public class tables {
    public static void main(String[] args){
        try{
            String userTable = "CREATE TABLE IF NOT EXISTS NEW_USER(user_id SERIAL NOT NULL PRIMARY KEY,name varchar(225),email varchar(225) NOT NULL UNIQUE,password varchar(225),securityQuestion varchar(500),answer varchar(500), status varchar(225))";
        DbOperations.setDataOrDelete(userTable,"User Table Created Successfully");
        }
        catch(Exception e){
            JOptionPane.showMessageDialog(null,e);
        }
    }
}
