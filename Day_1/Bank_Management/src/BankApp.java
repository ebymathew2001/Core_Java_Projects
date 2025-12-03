import java.util.Scanner;

public class BankApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank();
        boolean exit = false;

        do { // Start of do-while loop
            System.out.println("\n--- Bank Management Menu ---");
            System.out.println("1. Add Customer");
            System.out.println("2. Show All Customers");
            System.out.println("3. Deposit");
            System.out.println("4. Withdraw");
            System.out.println("5. Delete Customer");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            try {
                switch(choice) {
                    case 1:
                        System.out.print("Enter Customer ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();
                        System.out.print("Enter Phone: ");
                        String phone = sc.nextLine();
                        System.out.print("Enter Initial Balance: ");
                        double balance = sc.nextDouble();
                        Customer customer = new Customer(id, name, phone, balance);
                        bank.addCustomer(customer);
                        break;

                    case 2:
                        bank.showAllCustomers();
                        break;

                    case 3:
                        System.out.print("Enter Customer ID: ");
                        int depId = sc.nextInt();
                        System.out.print("Enter Amount to Deposit: ");
                        double depAmount = sc.nextDouble();
                        bank.deposit(depId, depAmount);
                        break;

                    case 4:
                        System.out.print("Enter Customer ID: ");
                        int witId = sc.nextInt();
                        System.out.print("Enter Amount to Withdraw: ");
                        double witAmount = sc.nextDouble();
                        bank.withdraw(witId, witAmount);
                        break;

                    case 5:
                        System.out.print("Enter Customer ID to Delete: ");
                        int delId = sc.nextInt();
                        bank.deleteCustomer(delId);
                        break;

                    case 6:
                        exit = true;
                        System.out.println("Exiting program...");
                        break;

                    default:
                        System.out.println("Invalid choice. Try again!");
                }
            } catch(Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        } while(!exit); // Continue looping until exit is true

        sc.close();
    }
}
