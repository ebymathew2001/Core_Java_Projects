public class Bank implements BankOperations {

    private Customer[] customers;
    private int count; // number of customers currently stored

    public Bank() {
        customers = new Customer[5]; // max 5 customers
        count = 0;
    }

    @Override
    public void addCustomer(Customer customer) throws ExceedLimitException {
        if (count >= 5) {
            throw new ExceedLimitException("Customer limit reached! Maximum 5 allowed.");
        }
        customers[count] = customer;
        count++;
        System.out.println("Customer added successfully!");
    }

    @Override
    public void showAllCustomers() {
        if(count == 0) {
            System.out.println("No customers to display.");
            return;
        }
        for (int i = 0; i < count; i++) {
            System.out.println(customers[i]);
        }
    }

    private int findCustomerIndex(int id) throws CustomerNotFoundException {
        for (int i = 0; i < count; i++) {
            if (customers[i].getCustomerId() == id) {
                return i;
            }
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
        customers[index].setAccountBalance(customers[index].getAccountBalance() + amount);
        System.out.println("Amount deposited successfully!");
    }

    @Override
    public void withdraw(int customerId, double amount)
            throws CustomerNotFoundException, InsufficientBalanceException {
        int index = findCustomerIndex(customerId);
        if (amount > customers[index].getAccountBalance()) {
            throw new InsufficientBalanceException("Insufficient balance!");
        }
        customers[index].setAccountBalance(customers[index].getAccountBalance() - amount);
        System.out.println("Amount withdrawn successfully!");
    }

    @Override
    public void deleteCustomer(int customerId) throws CustomerNotFoundException {
        int index = findCustomerIndex(customerId);
        for (int i = index; i < count - 1; i++) {
            customers[i] = customers[i + 1];
        }
        customers[count - 1] = null;
        count--;
        System.out.println("Customer deleted successfully!");
    }
}
