public class Wallet {

    private String ownerName;
    private double balance;

    public Wallet(String ownerName, double balance) {
        this.ownerName = ownerName;
        this.balance = balance;
    }

    public void addMoney(double amount) {
        if (amount > 0) {
            balance += amount;
        } else {
            System.out.println("Ошибка операции.");
        }
    }

    public void spendMoney(double amount) {
        if (amount > 0 && balance >= amount) {
            balance -= amount;
        } else {
            System.out.println("Ошибка операции или недостаточно средств.");
        }
    }

    public void checkBalance() {
        System.out.println("Остаток на счете: " + balance);
    }
}
