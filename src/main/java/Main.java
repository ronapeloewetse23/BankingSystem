import model.*;

public class Main {
    public static void main(String[] args) {
        Customer cust = new Customer("C001", "John", "Doe", "Gaborone");
        
        SavingsAccount savings = new SavingsAccount("ACC-S1", 1000.0, "Main Branch");
        cust.addAccount(savings);
        
        // Test savings withdrawal restriction
        savings.withdraw(100.0); 
        
        // Test interest calculation
        System.out.println("Savings Interest: " + savings.calculateInterest());
    }
}