// Encapsulates customer data and inherits from BankService
class Customer extends BankService {
    private String name;
    private int accNo;
    protected double balance;

    Customer(String name, int accNo, double balance) {
        this.name = name;
        this.accNo = accNo;
        this.balance = balance;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAccNo() { return accNo; }
    public void setAccNo(int accNo) { this.accNo = accNo; }

    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }

    public void deposit(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Amount must be positive");
        balance += amount;
        System.out.println("Deposited: " + amount);
    }

  

    // 1. Deposit with automatic regular bonus
    public void depositWithRegularBonus(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Amount must be positive");
        double bonus = (amount >= 1000) ? amount * 0.02 : amount * 0.01;
        balance += amount + bonus;
        System.out.println("Deposited: " + amount + " + Regular Bonus: " + bonus);
    }

    // 2. Fixed deposit based on amount and time
    public void fixedDeposit(double amount, int months) {
        if (amount <= 0 || months <= 0) throw new IllegalArgumentException("Amount and months must be positive");
        double rate = 0.01 + (months * 0.002); // Bonus increases with months
        double bonus = amount * rate;
        balance += amount + bonus;
        System.out.println("Fixed Deposit: " + amount + " for " + months + " months. Bonus: " + bonus);
    }

    
    

    public void withdraw(double amt) {
        if (amt <= 0 || amt > balance) throw new IllegalArgumentException("Invalid amount or insufficient funds");
        balance -= amt;
        System.out.println("Withdrawn: " + amt);
    }

    public void showBalance() {
        System.out.println("Balance: " + balance);
    }
}