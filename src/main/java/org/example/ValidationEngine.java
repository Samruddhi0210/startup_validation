package org.example;
import java.sql.Connection;
import java.sql.DriverManager;
import  java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ValidationEngine {
    static String url="jdbc:mysql://localhost:3306/startup_validation";
    static String user="root";
    static String password="samu022006";
    public static void generateReport(int ideaID){
        try {
            Connection con=DriverManager.getConnection(url,user,password);
            int marketScore=0;
            String marketQuery="SELECT score FROM Market_Analysis WHERE Idea_id=?";
            PreparedStatement marketStmt=con.prepareStatement(marketQuery);
            marketStmt.setInt(1,ideaID);
            ResultSet marketRs=marketStmt.executeQuery();
            if(marketRs.next()){
                marketScore=marketRs.getInt("score");
            }
            double avgRating=0;
            String feedbackQuery="SELECT AVG(Rating) AS avg_rating FROM Feedback WHERE Idea_id=?";
            PreparedStatement feedbackStmt = con.prepareStatement(feedbackQuery);
            feedbackStmt.setInt(1,ideaID);
            ResultSet feedbackRs=feedbackStmt.executeQuery();
            if(feedbackRs.next()){
                avgRating=feedbackRs.getDouble("avg_rating");
            }
            double avgInterest=0;
            String investorQuery="SELECT AVG(Interest_Level) AS avg_interest FROM Investor_Interest WHERE Idea_id=?";
            PreparedStatement investorStmt=con.prepareStatement(investorQuery);
            investorStmt.setInt(1,ideaID);
            ResultSet investorRS=investorStmt.executeQuery();
            if(investorRS.next()){
                avgInterest=investorRS.getDouble("avg_interest");
                double validationScore=(marketScore*5)+(avgRating*10)+(avgInterest*10);
                System.out.println("\n=====STARTUP VALIDATION REPORT=====");
                System.out.println("Idea ID:"+ideaID);
                System.out.println("Market Score:"+marketScore+"/10");
                System.out.println("Average Feedback:"+String.format("%.2f,avgRating")+"/5");
                System.out.println("Average Investor Interest:"+String.format("%.2f",avgInterest)+"/5");
                System.out.println("Overall Validation Score:"+validationScore+"/150");
                if (validationScore>=100){
                    System.out.println("Status:Highly Promising");
                }else if (validationScore>=70){
                    System.out.println("Status:Moderate Potential");
                }else {
                    System.out.println("Status:Needs Improvement");
                }
            }con.close();
        }catch (SQLException e){
            e.printStackTrace();
        }

    }
}
