package org.example;
import java.sql.Connection;
import java.sql.DriverManager;
import  java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;
public class FeedbackManager {
    static String url="jdbc:mysql://localhost:3306/startup_validation";
    static String user="root";
    static String password="samu022006";
    public static void giveFeedback(Scanner scanner) {
        System.out.print("Enter Idea ID: ");
        int ideaID=scanner.nextInt();
        System.out.print("Enter User ID: ");
        int userID=scanner.nextInt();
        System.out.print("Enter Rating (1-5): ");
        int rating=scanner.nextInt();
        System.out.print("Enter Comment: ");
        String comment=scanner.nextLine();
        try{
            Connection con=DriverManager.getConnection(url,user,password);
            String sql="INSERT INTO Feedback(Idea_id,user_id,Rating,Comment) VALUES(?,?,?,?)";
            PreparedStatement stmt=con.prepareStatement(sql);
            stmt.setInt(1, ideaID);
            stmt.setInt(2,userID);
            stmt.setInt(3,rating);
            stmt.setString(4,comment);
            stmt.executeUpdate();
            System.out.println("Feedback submitted successfully!");
            con.close();
        }catch (SQLException e){
            e.printStackTrace();
        }
    }
}
