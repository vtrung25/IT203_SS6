package BTTH;

import java.util.Scanner;

public class BankAccount {
    private String accountNumber;
    private String accountName;
    private double balance;

    public BankAccount() {
        accountNumber = "0336187077";
        accountName = "Nguyen Viet Trung";
        balance = 36000;
    }

    public BankAccount(String accNum, String accName, double balance) {
        this.accountNumber = accNum;
        this.accountName = accName;
        this.balance = balance;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void recharge() {
        Scanner scanner = new Scanner(System.in);
        double num;

        do {
            System.out.print("Nhập số tiền cần nạp: ");
            num = scanner.nextDouble();

            if (num > 0) {
                balance += num;
                System.out.println("Nạp tiền thành công");
            } else {
                System.out.println("Số tiền không hợp lệ");
            }
        } while (num <= 0);
    }

    public void withdraw() {
        Scanner scanner = new Scanner(System.in);
        double num;

        do {
            System.out.print("Nhập số tiền muốn rút: ");
            num = scanner.nextDouble();

            if (num <= 0) {
                System.out.println("Số tiền không hợp lệ");
            } else if (num > balance) {
                System.out.println("Tài khoản không đủ tiền");
            } else {
                balance -= num;
                System.out.println("Rút tiền thành công");
            }
        } while (num <= 0 || num > balance);
    }

    public void display() {
        System.out.println("Thông tin tài khoản:");
        System.out.printf(
                "Số tài khoản: %s\nTên tài khoản: %s\nSố dư: %.2f\n",
                accountNumber, accountName, balance
        );
    }
}

