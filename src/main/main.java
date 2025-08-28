/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package main;

import CONFIG.config;
import java.util.Scanner;

/**
 *
 * @author PC6
 */
public class main {
    public static void main(String[] args){
        config cf = new config();
        cf.connectDB();
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter student Id");
        int id = sc.nextInt();
        System.out.println("Enter First Name");
        String fn = sc.next();
        System.out.println("Enter Last Name");
        String ln = sc.next();
        
        String sql = "INSERT INTO tbl_student(s_id, s_fname, s_lname) VALUES (?, ?, ?)";
        
        cf.addRecord(sql, id, fn, ln);
        
        
    }
    
}