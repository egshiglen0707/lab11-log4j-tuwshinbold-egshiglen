package lab11.logging;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class BankAccount {
    private static final Logger logger = LogManager.getLogger(BankAccount.class);

    private double balance;

    public BankAccount(double initialBalance) {
        logger.trace("Entering BankAccount(initialBalance={})", initialBalance);
        if (initialBalance < 0) {
            logger.fatal("Critical configuration error: initial balance {} is invalid", initialBalance);
            throw new IllegalArgumentException("Initial balance cannot be negative.");
        }

        balance = initialBalance;
        logger.info("BankAccount created with initial balance={}", balance);
        logger.trace("Exiting BankAccount(...)");
    }

    public void deposit(double amount) {
        logger.trace("Entering deposit(amount={})", amount);
        if (amount <= 0) {
            logger.warn("Invalid deposit amount={}. Amount must be positive.", amount);
            logger.trace("Exiting deposit(amount={})", amount);
            return;
        }

        double before = balance;
        logger.debug("Balance before deposit={}", before);
        balance += amount;
        logger.debug("Balance after deposit={}", balance);
        logger.info("Deposited {} successfully. New balance={}", amount, balance);
        logger.trace("Exiting deposit(amount={})", amount);
    }

    public void withdraw(double amount) {
        logger.trace("Entering withdraw(amount={})", amount);
        if (amount <= 0) {
            logger.warn("Invalid withdraw amount={}. Amount must be positive.", amount);
            logger.trace("Exiting withdraw(amount={})", amount);
            return;
        }

        double before = balance;
        logger.debug("Balance before withdraw={}", before);

        if (amount > balance) {
            logger.error("Withdraw failed. Requested={}, available={}", amount, balance);
            logger.trace("Exiting withdraw(amount={})", amount);
            return;
        }

        balance -= amount;
        logger.debug("Balance after withdraw={}", balance);
        logger.info("Withdrew {} successfully. New balance={}", amount, balance);
        logger.trace("Exiting withdraw(amount={})", amount);
    }

    public double getBalance() {
        logger.trace("Entering getBalance()");
        logger.debug("Current balance={}", balance);
        logger.trace("Exiting getBalance() with balance={}", balance);
        return balance;
    }

    public static void emitFatalConfigurationExample(String environmentName) {
        logger.trace("Entering emitFatalConfigurationExample(environmentName={})", environmentName);
        if (environmentName == null || environmentName.isBlank()) {
            logger.fatal("Critical configuration missing: environmentName is not configured");
        }
        logger.trace("Exiting emitFatalConfigurationExample(environmentName={})", environmentName);
    }
}
