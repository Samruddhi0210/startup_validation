package org.example;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class UserManager {
    static String url="jdbc:mysql://localhost:3306/startup_validation";
    static String user="root";
    static String password="samu022006";

    public static void registerUser(Scanner scanner){
        System.out.print("Enter your name: ");
        String name=scanner.nextLine();
        System.out.print("Enter your email: ");
        String email=scanner.nextLine();
        System.out.print("Enter your password: ");
        String pass=scanner.nextLine();

        try{
            Connection con=DriverManager.getConnection(url,user,password);
            String sql="INSERT INTO USERS(Name,Email,Password) VALUES (?,?,?)";
            PreparedStatement stmt= con.prepareStatement(sql);
            stmt.setString(1,name);
            stmt.setString(2,email);
            stmt.setString(3,pass);
            stmt.executeUpdate();
            System.out.println(" Registration successful");
            con.close();
        }catch (SQLException e){
            e.printStackTrace();
        }
    }
}
