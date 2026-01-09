// Create a class BankAccount that encapsulates the following private fields:
// accountNumber (String)
// accountHolderName (String)
// balance (double)
// Requirements:
// Provide public getter and setter methods for all fields, except:
// The balance should not have a public setter (to protect it).
// Create two public methods:
// deposit(double amount) → Adds money to balance.
// Only allow positive amounts; otherwise, print an error.
// withdraw(double amount) → Subtracts money from balance.
// Only allow withdrawal if balance is sufficient; otherwise, print "Insufficient funds".
// In main() method:
// Create a BankAccount object.
// Set account details using setters.
// Deposit and withdraw amounts.
// Display the final balance using the getter.

public class BankAccount {

    private String accountNumber;
    private String accountHolderName;
    private double balance;

    public void setValue(String number, String name ){

        accountNumber = number;
        accountHolderName = name;

    }
    public String getAccountNumber(){
        return accountNumber;
    }
    public String getAccountHolderName(){
        return accountHolderName;

    }

    public double getBalance(){
        return balance;
    }

    public void deposit(double amount){
        if(amount > 0){
            balance += amount;
            System.out.println("Deposited amount : " + amount);
        }else{
            System.out.println("Invalid amount ");
        }

    }
    public void withdraw(double amount) {
        if (amount > 0 && balance >= amount) {
            balance -= amount;
            System.out.println("Withdrawn: ₹" + amount);
        } else if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
        } else {
            System.out.println("Insufficient funds");
        }
    }

    public void displayInfo(){

        System.out.println("Account Information");
        System.out.println("Bank Account number :" + getAccountNumber());
        System.out.println("Bank Account Name : " + getAccountHolderName());
        System.out.println("The currect balance : " + balance);
        
    }

    public static void main(String[] args) {
        
        BankAccount acc = new BankAccount();

        acc.setValue("BAK67533", "Gyan abhijeet");

        acc.deposit(5000.0);
        acc.withdraw(1222.0);
        acc.withdraw(6000.0);
        acc.deposit(90000.0);
        acc.withdraw(70000);
        System.out.println();
        acc.displayInfo();

    }


}




