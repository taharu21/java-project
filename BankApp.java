import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

public class BankApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        try {
            System.out.print("Enter your name: ");
            String name = sc.nextLine();

            int accNo = rand.nextInt(900000) + 100000; // Generates 6-digit account number
            System.out.println("Your account number: " + accNo);
            
            System.out.println("Initial deposit: ");
            double bal = sc.nextDouble();
            if (bal < 0) throw new IllegalArgumentException("Initial deposit must be positive");

            System.out.print("Are you a VIP? (yes/no): ");
            String isVip = sc.next();

            BankService cust = isVip.equalsIgnoreCase("yes") ? new VIPCustomer(name, accNo, bal) : new Customer(name, accNo, bal);

            while (true) {
                try {
                    System.out.println("\n1.Deposit");
                    System.out.println("2.Deposit with Regular Bonus");
                    System.out.println("3.Fixed Deposit with Time");
                    System.out.println("4.Withdraw");
                    System.out.println("5.Show Balance");
                    System.out.println("0.Exit");
                    System.out.print("Choice: ");
                    int ch = sc.nextInt();

                    switch (ch) {
                        case 1:
                            System.out.print("Enter amount: ");
                            cust.deposit(sc.nextDouble());
                            break;
                       
                        case 2:
                            System.out.print("Enter amount: ");
                            ((Customer) cust).depositWithRegularBonus(sc.nextDouble());
                            break;
                        case 3:
                            System.out.print("Enter amount: ");
                            double fdAmount = sc.nextDouble();
                            System.out.print("Enter months: ");
                            int months = sc.nextInt();
                            ((Customer) cust).fixedDeposit(fdAmount, months);
                            break;
                        case 4:
                            System.out.print("Enter amount: ");
                            cust.withdraw(sc.nextDouble());
                            break;
                       
                        case 5:
                            cust.showBalance();
                            break;
                        case 0:
                            System.out.println("Exiting...");
                            return;
                        default:
                            System.out.println("Invalid choice!");
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Invalid input! Enter numbers only.");
                    sc.nextLine();
                } catch (IllegalArgumentException e) {
                    System.out.println("Error: " + e.getMessage());
                }
            }
        } catch (Exception e) {
            System.out.println("Setup Error: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}