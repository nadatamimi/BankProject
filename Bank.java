package bank;
import java.util.Scanner;
public class Bank {
    static Scanner sc = new Scanner (System.in);
    public static void main(String[] args) {
        
        
        double balance = 1000;
        boolean isRunning=true;
        int choice;
        
        while(isRunning){
        System.out.println("===================");
        System.out.println("Bank :");
        System.out.println("===================");
        System.out.println("1. Show balance ");
        System.out.println("2. Deposit ");
        System.out.println("3. Withdraw");
        System.out.println("4. Exit");
        System.out.println("===================");
        
        System.out.println("Enter your choice :");
        choice = sc.nextInt();
        
        switch (choice){
            case 1 -> Showbalance(balance);
            case 2 -> balance = balance + Deposit();
            case 3 -> balance = balance - withdraw(balance);
            case 4 -> isRunning = false;
            default -> System.out.println("Invalid number");
    }
        }
            }
    
        static void Showbalance(double balance){
            System.out.printf("$%.3f \n" , balance);
    } 
        static double Deposit(){
            double amount ;
            System.out.println("Enter your amount to be deposited:");
            amount = sc.nextDouble();
            // the amount can't be negative number
            if (amount < 0 ){
                System.out.println("Invalid.");
                return 0;
            }else{
                return amount;
            } 
        }
        static double withdraw(double balance){
            double amount ;
            System.out.print("Enter amount to bewithdraw :");
            amount = sc.nextDouble();
            
            //if they want withdrawal but they dont have enough money
            if (amount > balance){
                System.out.println("Insufficient funds");
                return 0;
            }else if (amount < 0 ){
                System.out.println("Invalid.");
                return 0;
            }else{
               return amount; 
            }
                
            
        }
        
}
