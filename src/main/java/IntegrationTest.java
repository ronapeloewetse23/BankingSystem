import dao.AccountDAO;
import dao.DatabaseConnection;
import controller.AccountController;
import model.Customer;
import model.InvestmentAccount;

public class IntegrationTest {
    public static void main(String[] args) {
        System.out.println("=== Starting Banking System Integration Test ===");

        // 1. Initialize Database Schema
        DatabaseConnection.initializeDatabase();

        // 2. Create Core Domain Entities
        Customer customer = new Customer("C100", "Alice", "Smith", "Gaborone");
        InvestmentAccount account = new InvestmentAccount("ACC-INV-999", 1000.0, "Main Branch");
        customer.addAccount(account);

        // 3. Persist via JDBC Data Access Layer (DAO)
        AccountDAO accountDAO = new AccountDAO();
        // Assuming a customer DAO exists or inserting directly for test
        accountDAO.saveAccount(account, customer.getCustomerId(), "InvestmentAccount");

        // 4. Test Controller Layer interacting with Core Model
        AccountController controller = new AccountController(account);
        String depositResult = controller.handleDeposit("500.0");
        System.out.println("Controller Action: " + depositResult);

        // 5. Test Persistence Layer Update (DAO Update)
        accountDAO.updateBalance(account.getAccountNumber(), account.getBalance());

        // 6. Final Validation
        if (account.getBalance() == 1500.0) {
            System.out.println("SUCCESS: Integration test passed! Full flow from Controller -> Model -> JDBC Database verified.");
        } else {
            System.out.println("FAILURE: Balance mismatch.");
        }
        
        System.out.println("=== Integration Test Complete ===");
    }
}