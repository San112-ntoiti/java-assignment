package Lecture4_interfaces_abstract_classes;

import org.jetbrains.annotations.NotNull;

import java.util.Calendar;

public class WithdrawalTransaction extends BaseTransaction {
    public WithdrawalTransaction(int amount, @NotNull Calendar date) {
        super(amount, date);
    }

    private boolean checkDepositAmount(int amt) {
        if (amt < 0) {
            return false;
        } else {
            return true;
        }
    }

    // Method to reverse the transaction
    public boolean reverse() {
        // Restore the previous balance on the account this transaction was applied to
        if (lastAppliedAccount == null) return false;
        lastAppliedAccount.setBalance(previousBalance);
        // clear recorded state
        lastAppliedAccount = null;
        previousBalance = 0;
        return true;
    } // return true if reversal was successful

    // Method to print a transaction receipt or details
    public void printTransactionDetails() {
        System.out.println("Withdrawal Transaction: " + this.toString());
    }

    /*
    implementing different form of withdrawal
     */
    private BankAccount lastAppliedAccount = null;
    private double previousBalance = 0.0;

    // Standard apply that throws if insufficient funds
    public void apply(BankAccount ba) throws InsufficientFundsException {
        double curr_balance = ba.getBalance();
        previousBalance = curr_balance;
        if (curr_balance >= getAmount()) {
            ba.setBalance(curr_balance - getAmount());
            lastAppliedAccount = ba;
        } else {
            // do not modify account here, signal the problem
            lastAppliedAccount = ba;
            throw new InsufficientFundsException("Insufficient funds: needed " + getAmount() + ", available " + curr_balance);
        }
    }

    /**
     * Overloaded apply: attempt to withdraw available balance when there are insufficient funds.
     * Uses try/catch/finally to demonstrate exception handling and records any amount not withdrawn.
     */
    public void apply(BankAccount ba, boolean withdrawAvailable) {
        double notWithdrawn = 0.0;
        try {
            double curr_balance = ba.getBalance();
            previousBalance = curr_balance;
            if (curr_balance >= getAmount()) {
                ba.setBalance(curr_balance - getAmount());
                lastAppliedAccount = ba;
                System.out.println("Withdrawal successful: " + getAmount());
            } else if (curr_balance > 0) {
                // withdraw what is available and record remainder
                notWithdrawn = getAmount() - curr_balance;
                ba.setBalance(0);
                lastAppliedAccount = ba;
                throw new InsufficientFundsException("Partial withdrawal: withdrew " + curr_balance + ", not withdrawn " + notWithdrawn);
            } else {
                throw new InsufficientFundsException("No funds available");
            }
        } catch (InsufficientFundsException e) {
            System.out.println("Handled InsufficientFundsException: " + e.getMessage());
        } finally {
            if (notWithdrawn > 0) {
                System.out.println("Amount not withdrawn: " + notWithdrawn);
            }
        }
    }

    /*
    Assignment 1 Q3: Write the Reverse method - a method unique to the WithdrawalTransaction Class
     */
}

