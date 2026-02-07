package banksystem;
public class Bank {
    Customer customers[];
    int numberOfCustomers = 0;

    public Bank() {
        customers = new Customer[6];

    }

    public void addCustomer(String firstName, String lastName) {
        Customer c = new Customer(firstName, lastName);
        customers[numberOfCustomers] = c;
        numberOfCustomers++;

    }

    public int getNumberOfCustomers() {
        return numberOfCustomers;
    }

    public Customer getCustomer(int index) {
        return customers[index];
    }
}
