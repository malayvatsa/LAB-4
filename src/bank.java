import java.util.Scanner;

class account {
    static int nextAccNo = 1000;
    int accNo;
    String name;
    String type;
    double balance;
    int day, month, year;

    account(String name, String type, double balance, int day, int month, int year) {
        this.accNo = nextAccNo++;
        this.name = name;
        this.type = type;
        this.balance = balance;
        this.day = day;
        this.month = month;
        this.year = year;
    }

    void checkBalance() {
        System.out.println("Account No: " + accNo);
        System.out.println("Balance: " + balance);
    }

    void deposit(double amt, int d, int m, int y) {
        balance += amt;
        day = d;
        month = m;
        year = y;
        System.out.println("Amount Deposited");
    }

    void withdraw(double amt) {
        System.out.println("Withdraw");
    }
}

class StandardAccount extends account {
    StandardAccount(String name, double balance, int day, int month, int year) {
        super(name, "Standard", balance, day, month, year);
    }

    void withdraw(double amt) {
        if (amt <= 100000) {
            balance -= amt;
            System.out.println("Withdrawn: " + amt);
        } else if (amt <= 500000) {
            double penalty = amt * 0.0005;
            balance -= (amt + penalty);
            System.out.println("Withdrawn: " + amt);
            System.out.println("Penalty: " + penalty);
        } else {
            System.out.println("Limit Exceeded");
        }
    }
}

class PremiumAccount extends account {
    PremiumAccount(String name, double balance, int day, int month, int year) {
        super(name, "Premium", balance, day, month, year);
    }

    void withdraw(double amt) {
        if (amt <= 1000000) {
            balance -= amt;
            System.out.println("Withdrawn: " + amt);
        } else {
            System.out.println("Limit Exceeded");
        }
    }
}

class BankDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter name");
        String name = sc.nextLine();

        System.out.println("Enter account type (1-Standard 2-Premium)");
        int choice = sc.nextInt();

        System.out.println("Enter initial balance");
        double bal = sc.nextDouble();

        System.out.println("Enter last deposit date (day month year)");
        int d = sc.nextInt();
        int m = sc.nextInt();
        int y = sc.nextInt();

        account acc;

        if (choice == 1)
            acc = new StandardAccount(name, bal, d, m, y);
        else
            acc = new PremiumAccount(name, bal, d, m, y);

        acc.checkBalance();

        System.out.println("Enter deposit amount");
        double dep = sc.nextDouble();
        acc.deposit(dep, d, m, y);
        acc.checkBalance();

        System.out.println("Enter withdrawal amount");
        double wd = sc.nextDouble();
        acc.withdraw(wd);
        acc.checkBalance();
    }
}