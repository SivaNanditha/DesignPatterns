package com.design.proxy;

public class ATM implements Account {

    private BankAccount bankAccount;
    private boolean isAuthenticated;

    public ATM(boolean isAuthenticated) {
        this.isAuthenticated = isAuthenticated;
    }

    @Override
    public void withDraw() {
        if (!isAuthenticated) {
            System.out.println("Authentication failed! Cannot withdraw.");
            return;
        }

        if (bankAccount == null) {
            bankAccount = new BankAccount(); // lazy creation
        }

        System.out.println("ATM processing request...");
        bankAccount.withDraw();
    }

    @Override
    public void getAccountNumber() {
        System.out.println("Fetching account number via ATM");
    }
}
