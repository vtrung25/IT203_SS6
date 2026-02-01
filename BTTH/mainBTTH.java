package BTTH;

public class mainBTTH {
    public static void main(String[] args) {
        BankAccount b1 = new BankAccount();
        BankAccount b2 = new BankAccount("012345678","Nguyễn Việt T", 18000);

        b1.recharge();
//        b2.recharge();
//        b1.withdraw();
        b2.withdraw();
        b1.display();
        b2.display();
    }
}
