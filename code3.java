class Account {
    public void deposit(int amount) {
        System.out.println("Deposited: " + amount);
    }
}

class Loan {
    public void sanction(int amount) {
        System.out.println("Loan sanctioned: " + amount);
    }
}

class MainBank {
    public static void main(String[] args) {
        Account a = new Account();
        Loan l = new Loan();
        a.deposit(2000);
        l.sanction(50000);
    }
}
