//Create a class BankAccount with deposit() and withdraw()
//methods to update balance.

public class BankAccount {
     double balance;

     void deposit(double amount) {
         balance += amount;
         System.out.println("Deposited: " + amount);
         System.out.println("Current balance: " + balance);
     }

     void withdraw(double amount) {
         if (amount <= balance) {
             balance -= amount;
             System.out.println("Withdrawn: " + amount);
         } else {
             System.out.println("Insufficient balance!");
         }
         System.out.println("Current balance: " + balance);
     }

     public static void main(String[] args) {
         BankAccount acc = new BankAccount();
         acc.deposit(1000);
         acc.withdraw(300);
         acc.withdraw(800);
     }
 }
    //5.	Create a class BankAccount with
    // deposit() and withdraw() methods to update balance.




