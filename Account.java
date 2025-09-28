package BankAccounts;

public class Account {
    private String id;
    private String name;
    private String contact;
    private int bal;

    public Account(String id, String name, String contact, int bal) {
        this.id = id;
        this.name = name;
        this.contact = contact;
        if (bal < 0) {
            System.out.println("No balance. Setting balance to 0.");
            this.bal = 0;
        } else {
            this.bal = bal;
        }
    }

    public int getBalance() {
        return bal;
    }

    public int interestCalculation(int interest) {
        return (bal * interest) / 12;
    }

    public void deposit(int deposit_amount) {
        bal += deposit_amount;
        System.out.println("Deposit Successful");
        System.out.println("Balance: " + bal);
    }

    public void withdrawal(int withdraw_amount) {
        if (bal >= withdraw_amount) {
            bal -= withdraw_amount;
            System.out.println("Withdrawal Successful");
            System.out.println("Balance: " + bal);
        } else {
            System.out.println("Insufficient Funds");
        }
    }
}
 
