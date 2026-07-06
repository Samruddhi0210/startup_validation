package org.example;
import java.sql.Connection;
import java.sql.DriverManager;
import  java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;


public class IdeaManager {
    static String url="jdbc:mysql:localhost:3306/statup_validation";
    static String user="root";
    static String password="samu022006";
    public static void submitIdea(Scanner scanner){
        System.out.print("Enter User ID: ");
        int userID=scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter Title: ");
        String title=scanner.nextLine();
        System.out.print("Enter Description: ");
        String description=scanner.nextLine();
        System.out.print("Enter Category");
        String category=scanner.nextLine();

        try{
            Connection con= DriverManager.getConnection(url,user,password);
            String sql= "INSERT INTO Ideas(User_id,Title,Description,Category) values(?,?,?,?";
            PreparedStatement stmt=con.prepareStatement(sql);
            stmt.setInt(1,userID);
            stmt.setString(2,title);
            stmt.setString(3,description);
            stmt.setString(4,category);
            stmt.executeUpdate();
            System.out.println("Idea submitted successfully");
            con.close();
        }catch (SQLException e){
            e.printStackTrace();
        }
    }
    public static void viewIdeas(){
        try{
            Connection con=DriverManager.getConnection(url,user,password);
            String sql= "SELECT*FROM Ideas";
            PreparedStatement stmt= con.prepareStatement(sql);
            ResultSet rs=stmt.executeQuery();
            System.out.println("\n==All Ideas==");
            while(rs.next()){
                System.out.println("ID: "+rs.getInt("Idea_id"));
                System.out.println("TitleE: "+rs.getString("Title"));
                System.out.println("Category1: "+rs.getString("Category"));
                System.out.println("Description: "+rs.getString("Description"));
                System.out.println("---");
            }con.close();

        }catch (SQLException e){
            e.printStackTrace();

        }
    }


}

