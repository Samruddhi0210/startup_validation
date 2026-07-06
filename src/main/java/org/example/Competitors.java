package org.example;

import  java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class Competitors {
    static String url="jdbc:mysql:localhost:3306/statup_validation";
    static String user="root";
    static String password="samu022006";
    public  static void addCompetitor(Scanner scanner) {
        System.out.print("Enter Idea ID: ");
        int ideaID = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter Competitor Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Competitor Website: ");
        String website = scanner.nextLine();
        System.out.print("Enter Competitor Strength: ");
        String strength = scanner.nextLine();
        try{
            Connection con=DriverManager.getConnection(url,user,password);
            String sql="INSERT INTO Competitors(Idea_id,Name,Website,Strength) VALUES (?,?,?,?)";
            PreparedStatement stmt=con.prepareStatement(sql);
            stmt.setInt(1,ideaID);
            stmt.setString(2,name);
            stmt.setString(3,website);
            stmt.setString(4,strength);
            stmt.executeUpdate();
            System.out.println("Competitors added successfully!");
            con.close();

        }catch (SQLException e){
            e.printStackTrace();
        }
    }
    }

