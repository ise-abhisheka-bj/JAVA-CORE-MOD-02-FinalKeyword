package com.jsp.Mod2.Final;

/**
 * Topic: Final Variable and Final Method
 * Real-World Example: Banking Rules
 */
class BankRules {
    // 1. Final Variable (Constant)
    final double INTEREST_RATE = 7.5;

    // 2. Final Method (Cannot be overridden)
    public final void displayBankPolicy() {
        System.out.println("Policy: All accounts must maintain a minimum balance.");
    }
}

public class FinalPractice extends BankRules {

    // Example of a normal variable
    int balance = 5000;

    public void updateDetails() {
        // INTEREST_RATE = 8.0; // ERROR: Cannot assign a value to final variable
        balance = 6000;       // Works fine
        System.out.println("Updated Balance: " + balance);
        System.out.println("Fixed Interest Rate: " + INTEREST_RATE + "%");
    }

    /* // ERROR: Cannot override the final method from BankRules
    public void displayBankPolicy() {
        System.out.println("New Policy!");
    }
    */

    public static void main(String[] args) {
        FinalPractice myAcc = new FinalPractice();
        myAcc.displayBankPolicy();
        myAcc.updateDetails();
    }
}