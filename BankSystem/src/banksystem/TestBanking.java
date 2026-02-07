package banksystem;
public class TestBanking{
    public static void main(String[] args) {
        Bank bank = new Bank();
        Customer customer1;
        bank.addCustomer("Jane", "Smith");
        customer1 = bank.getCustomer(0);
        Account account1 = new Account(500.00);
        Customer customer2;
        bank.addCustomer("Owen", "Bryant");
        customer2 = bank.getCustomer(1);
        Account account2 = new Account(500.00);
        Customer customer3;
        bank.addCustomer("Tim", "Soley");
        customer3 = bank.getCustomer(2);
        Customer customer4;
        bank.addCustomer("Maria", "Soley");
        customer4 = bank.getCustomer(3);
        Account account3 = new Account(500.00);
        System.out.println("Jane Smith Account \\");
        customer1.setAccount(account1);
        System.out.println("Withdraw 150.00: " + account1.withdraw(150.00));
        System.out.println("Deposit 22.50: " + account1.deposit(22.50));
        System.out.println("Withdraw 47.62: " + account1.withdraw(47.62));
        System.out.println("Withdraw 400.00: " + account1.withdraw(400.00));
        System.out.println("Customer [" + customer1.getLastName() + "," + customer1.getFirstName() + "] has a balance of " + account1.getbalance());
        System.out.println("---------------------------------------");
        System.out.println("");
        System.out.println("Owen Bryant Account \\");
        customer2.setAccount(account2);
        System.out.println("Withdraw 150.00: " + account2.withdraw(150.00));
        System.out.println("Deposit 22.50: " + account2.deposit(22.50));
        System.out.println("Withdraw 47.62: " + account2.withdraw(47.62));
        System.out.println("Withdraw 400.00: " + account2.withdraw(400.00));
        System.out.println("Customer [" + customer2.getLastName() + "," + customer2.getFirstName() + "] has a balance of " + account2.getbalance());
        System.out.println("---------------------------------------");
        System.out.println("");
        System.out.println("Tim Soley Account \\");
        customer2.setAccount(account3);
        System.out.println("Withdraw 150.00: " + account3.withdraw(150.00));
        System.out.println("Deposit 22.50: " + account3.deposit(22.50));
        System.out.println("Withdraw 47.62: " + account3.withdraw(47.62));
        System.out.println("Withdraw 400.00: " + account3.withdraw(400.00));
        System.out.println("Customer [" + customer3.getLastName() + "," + customer3.getFirstName() + "] has a balance of " + account3.getbalance());
        System.out.println("---------------------------------------");
        System.out.println("");
        System.out.println("Maria Soley Account \\");
        System.out.println("Deposit 150.00: " + account3.deposit(150.00));
        System.out.println("Withdraw 750.00: " + account3.withdraw(750.00));
        System.out.println("Customer [" + customer4.getLastName() + "," + customer4.getFirstName() + "] has a balance of " + account3.getbalance());

    }
}