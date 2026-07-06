package org.example;
import java.util.Scanner;
public class Main {
    public static void main(String[] args){
        Scanner scanner=new Scanner(System.in);
        int choice;
        do{
            System.out.println("\n==Startup Idea Validation System===");
            System.out.println("1. Register");
            System.out.println("2. Submit Idea");
            System.out.println("3. View Ideas");
            System.out.println("4. Give Feedback");
            System.out.println("5,Generate Validation Report");
            System.out.println("6.Market Analysis");
            System.out.println("7.Add Competitor");
            System.out.println("8.Investor Interest");
            System.out.println("9.Exit");
            System.out.print("Enter your choice: ");
            choice= scanner.nextInt();
            scanner.nextLine();

            switch(choice){
                case 1:
                    UserManager.registerUser(scanner);
                    break;
                case 2:
                    IdeaManager.submitIdea(scanner);
                    break;
                case 3:
                    IdeaManager.viewIdeas();
                    break;
                case 4:
                    FeedbackManager.giveFeedback(scanner);
                    break;
                case 5:
                    System.out.println("Enter Idea ID: ");
                    int ideaID=scanner.nextInt();
                    scanner.nextLine();
                    ValidationEngine.generateReport(ideaID);
                    break;
                case 6:
                    MarketAnalysis.addMarketAnalysis(scanner);
                    break;
                case 7:
                    Competitors.addCompetitor(scanner);
                    break;
                case 8:
                    InvestorInterest.addInvestorInterest(scanner);
                    break;
                case 9:
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Coming soon!");
            }
        }while (choice != 9);
    }
}