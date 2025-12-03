public interface BankOperations {

    void addCustomer(Customer customer) throws ExceedLimitException;

    void showAllCustomers();

    void deposit(int customerId, double amount)
            throws CustomerNotFoundException, ExceedLimitException;

    void withdraw(int customerId, double amount)
            throws CustomerNotFoundException, InsufficientBalanceException;

    void deleteCustomer(int customerId)
            throws CustomerNotFoundException;

}
