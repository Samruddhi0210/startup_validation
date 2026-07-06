package org.example;
import  java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class MarketAnalysis {
    static String url="jdbc:mysql:localhost:3306/statup_validation";
    static String user="root";
    static String password="samu022006";
    public  static void addMarketAnalysis(Scanner scanner){
        System.out.print("Enter Idea ID: ");
        int ideaID =scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter Market Size: ");
        String marketSize=scanner.nextLine();
        System.out.print("Enter Target Audience: ");
        String targetAudience=scanner.nextLine();
        System.out.print("Enter Score(1-10): ");
        int score=scanner.nextInt();
        try{
            Connection con=DriverManager.getConnection(url,user,password);
            String sql="INSERT INTO Market_Analysis(Idea_id,Market_Size,Target_Audience,Score) VALUES (?,?,?,?)";
            PreparedStatement stmt=con.prepareStatement(sql);
            stmt.setInt(1,ideaID);
            stmt.setString(2,marketSize);
            stmt.setString(3,targetAudience);
            stmt.setInt(4,score);
            System.out.println("Market Analysis added successfully!");
            con.close();

       }catch (SQLException e){
            e.printStackTrace();
        }
    }
}
