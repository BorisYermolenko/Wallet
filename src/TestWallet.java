public class TestWallet {

    public static void main(String[] args) {
        Wallet wallet = new Wallet("Boris", 100);

        System.out.println("Пополнение на 200.");
        wallet.addMoney(200);
        wallet.checkBalance();
        System.out.println("-----------");

        System.out.println("Пополнение на -200.");
        wallet.addMoney(-200);
        wallet.checkBalance();
        System.out.println("-----------");

        System.out.println("Снятие 200");
        wallet.spendMoney(200);
        wallet.checkBalance();
        System.out.println("-----------");

        System.out.println("Снятие -200");
        wallet.spendMoney(-200);
        wallet.checkBalance();
        System.out.println("-----------");

        System.out.println("Снятие 0");
        wallet.spendMoney(0);
        wallet.checkBalance();
        System.out.println("-----------");

        System.out.println("Снятие 200");
        wallet.spendMoney(200);
        wallet.checkBalance();
        System.out.println("-----------");
    }

}
