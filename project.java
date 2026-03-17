import java.util.*;
public class project{
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        int balance=10000;
        int choice;
        System.out.println("###############################");
        System.out.println("Welcome to ATM for Transactions");
        System.out.println("###############################");
        System.out.println("Login");
        System.out.print("Enter your phone number: ");
        int number=scan.nextInt();
        scan.nextLine();
        int pass=12345;
        System.out.print("Enter your password: ");
        int pin=scan.nextInt();
        if (pass==pin){
        System.out.println("###############################");
        System.out.println("Menue");
        System.out.println("###############################");
        }else{
        System.out.println("Invalid Password");
        }
        while(true){
        System.out.println("1.Check Balance");
        System.out.println("2.Deposit");
        System.out.println("3.WithDraw");
        System.out.println("4.Exit");
        System.out.println("###############################");
        System.out.print("Enter your choice: ");
        choice=scan.nextInt();
        if(choice==1){
        System.out.println("Balance = "+balance);
        System.out.println("###############################");
        }else if (choice==2){
        System.out.print("Deposit = ");
        int deposit=scan.nextInt();
        int total = balance + deposit;
        System.out.println("Total Balance = "+total);
        System.out.println("###############################");
        }else if(choice==3){
        System.out.print("WithDraw = ");
        int withDraw=scan.nextInt();
        if(withDraw<=10000){
        int subtract = balance - withDraw;
        System.out.println("Remaining Balance = "+subtract);
        System.out.println("###############################");
        }else{
        System.out.println("Insufficient Balance");
        } 
        }else if(choice==4){
        System.out.println("Thanks for using ATM");
        break;
            }            
        }

        
        
        

    }
}
