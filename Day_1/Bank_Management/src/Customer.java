public class Customer {
    private int customerId;
    private String name;
    private String phone;
    private double accountBalance;

    public Customer(int customerId, String name, String phone, double accountBalance) {
        this.customerId = customerId;
        this.name = name;
        this.phone = phone;
        this.accountBalance = accountBalance;
    }

    public int getCustomerId() {
        return customerId;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public double getAccountBalance() {
        return accountBalance;
    }

    public void setAccountBalance(double accountBalance) {
        this.accountBalance = accountBalance;
    }

    @Override
    public String toString() {
        return "Customer ID: " + customerId +
                ", Name: " + name +
                ", Phone: " + phone +
                ", Balance: " + accountBalance;
    }
}
