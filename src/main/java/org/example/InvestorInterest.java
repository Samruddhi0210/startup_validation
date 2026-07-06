package org.example;
import  java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class InvestorInterest {
    static String url = "jdbc:mysql:localhost:3306/statup_validation";
    static String user = "root";
    static String password = "samu022006";

    public static void addInvestorInterest(Scanner scanner) {
        System.out.print("Enter Idea ID: ");
        int ideaID = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter Investor Name: ");
        String investorName = scanner.nextLine();
        System.out.print("Enter Interest Level: ");
        int interestLevel = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter Comment: ");
        String comment = scanner.nextLine();
        try {
            Connection con = DriverManager.getConnection(url, user, password);
            String sql = "INSERT INTO Investors(Idea_id,Investor_Name,Interest_Level,Comment) VALUES (?,?,?,?)";
            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setInt(1, ideaID);
            stmt.setString(2, investorName);
            stmt.setInt(3, interestLevel);
            stmt.setString(4, comment);
            stmt.executeUpdate();
            System.out.println("Investor Interest added successfully!");
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

    }
}