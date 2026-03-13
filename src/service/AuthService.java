package service;

import model.Customer;
import util.FileManager;
import util.IdGenerator;

public class AuthService {

    private FileManager fileManager = new FileManager();

    public boolean register(String username, String password, String email) {
        if (fileManager.customerExists(username)) {
            return false;
        }

        Customer customer = new Customer(
                IdGenerator.generateUserId(),
                username,
                password,
                email
        );
        fileManager.saveCustomer(customer);

        BankService bankService = new BankService();
        bankService.createSavingsAccount(username, 4.0, 50000);

        return true;
    }

    public boolean login(String username, String password) {
        Customer customer = fileManager.getCustomer(username);
        return customer != null && customer.getPassword().equals(password);
    }
}