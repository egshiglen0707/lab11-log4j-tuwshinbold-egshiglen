package lab11.logging;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class LoggingDemoApplication {
    private static final Logger logger = LogManager.getLogger(LoggingDemoApplication.class);

    private LoggingDemoApplication() {
    }

    public static void main(String[] args) {
        logger.info("Starting Lab 11 Log4j demo application");

        BankAccount account = new BankAccount(500.0);
        account.deposit(200.0);
        account.deposit(-25.0);
        account.withdraw(100.0);
        account.withdraw(2000.0);
        account.withdraw(0.0);
        account.getBalance();

        Customer safeCustomer = new Customer("Bat", "bat@example.com");
        safeCustomer.getDomain();

        Customer nullEmailCustomer = new Customer("Saraa", null);
        nullEmailCustomer.getDomain();

        Customer malformedCustomer = new Customer("Bold", "bold-at-example");
        malformedCustomer.getDomain();

        BankAccount.emitFatalConfigurationExample("");
        logger.info("Finished Lab 11 Log4j demo application");
    }
}
