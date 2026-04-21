package lab11.logging;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Customer {
    private static final Logger logger = LogManager.getLogger(Customer.class);

    private final String name;
    private final String email;

    public Customer(String name, String email) {
        this.name = name;
        this.email = email;
        logger.debug("Customer created: name={}, email={}", name, mask(email));
    }

    public String getDomain() {
        logger.trace("Entering getDomain() for name={}", name);
        logger.debug("getDomain called with email={}", mask(email));

        if (email == null || email.isBlank()) {
            logger.warn("Customer {} has null or blank email. Domain cannot be resolved.", name);
            logger.trace("Exiting getDomain() with fallback domain=UNKNOWN");
            return "UNKNOWN";
        }

        int atIndex = email.indexOf('@');
        logger.debug("Computed atIndex={} for customer={}", atIndex, name);

        if (atIndex < 0 || atIndex == email.length() - 1) {
            logger.warn("Customer {} has invalid email format={}", name, mask(email));
            logger.trace("Exiting getDomain() with fallback domain=UNKNOWN");
            return "UNKNOWN";
        }

        String domain = email.substring(atIndex + 1).toUpperCase();
        logger.info("Resolved domain for customer {} as {}", name, domain);
        logger.trace("Exiting getDomain() with domain={}", domain);
        return domain;
    }

    public static String mask(String value) {
        if (value == null || value.isBlank()) {
            return "***";
        }

        if (value.length() < 4) {
            return "***";
        }

        return value.substring(0, 2) + "***" + value.substring(value.length() - 2);
    }
}
