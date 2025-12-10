/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.avanabeadsandbeyond.dao;

import com.avanabeadsandbeyond.model.User;

/**
 *
 * @author Megha Gatty
 */
public class UserDao {

    public static void save(User user) {
        
        String query = "insert into new_user(name,email,password,securityQuestion,answer) values('" + user.getName() + "','" + user.getEmail()
                + "','" + user.getPassword() + "','" + user.getSecurityQuestion() + "','" + user.getAnswer() + "');";
        DbOperations.setDataOrDelete(query, "User Data saved successfully");
    }
}
