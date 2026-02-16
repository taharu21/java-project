// VIPCustomer overrides withdraw (demonstrates inheritance and overriding)
class VIPCustomer extends Customer {
    VIPCustomer(String name, int accNo, double balance) {
        super(name, accNo, balance);
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Invalid amount");
        if (amount > balance) throw new IllegalArgumentException("Insufficient funds");
        balance -= amount;
        System.out.println("VIP Withdrawn: " + amount);
    }

    
}