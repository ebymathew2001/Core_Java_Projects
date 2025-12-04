import java.util.ArrayList;

public class Bank implements BankOperations {

    private ArrayList<Customer> customers;


    public Bank() {
        customers = new ArrayList<>(); // max 5 customers
    }

    @Override
    public void addCustomer(Customer customer) throws ExceedLimitException {
        if (customers.size() >=5) throw new ExceedLimitException("Max 5 customers allowed");
        customers.add(customer);
        System.out.println("Customer added successfully!");
    }

    @Override
    public void showAllCustomers() {
        if(customers.isEmpty()) {
            System.out.println("No customers to display.");
            return;
        }

        for(Customer c : customers) {
            System.out.println(c);
        }
    }


    private int findCustomerIndex(int id) throws CustomerNotFoundException {
        for(int i = 0; i < customers.size(); i++) {
            if(customers.get(i).getCustomerId() == id) return i;
        }
        throw new CustomerNotFoundException("Customer not found!");
    }

    @Override
    public void deposit(int customerId, double amount)
            throws CustomerNotFoundException, ExceedLimitException {
        int index = findCustomerIndex(customerId);
        if (amount > 100000) { // example overflow limit
            throw new ExceedLimitException("Deposit exceeds maximum allowed limit!");
        }
        customers.get(index).setAccountBalance(customers.get(index).getAccountBalance() + amount);
        System.out.println("Amount deposited successfully!");
    }

    @Override
    public void withdraw(int customerId, double amount)
            throws CustomerNotFoundException, InsufficientBalanceException {
        int index = findCustomerIndex(customerId);
        if (amount > customers.get(index).getAccountBalance()) {
            throw new InsufficientBalanceException("Insufficient balance!");
        }
        customers.get(index).setAccountBalance(customers.get(index).getAccountBalance() - amount);
        System.out.println("Amount withdrawn successfully!");
    }

    @Override
    public void deleteCustomer(int customerId) throws CustomerNotFoundException {
        int index = findCustomerIndex(customerId);
        customers.remove(index);
        System.out.println("Customer deleted successfully!");
    }
}
