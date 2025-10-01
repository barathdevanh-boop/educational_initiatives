package com.smarthome.utils;
import java.util.concurrent.TimeUnit;
import java.util.function.Supplier;
import java.util.logging.Logger;
public final class RetryPolicy {
    private static final Logger LOGGER = Logger.getLogger(RetryPolicy.class.getName());
    private RetryPolicy() {}
    public static <T> T executeWithRetry(Supplier<T> action, int maxAttempts, long initialBackoffMillis) {
        if (action == null) throw new IllegalArgumentException("action cannot be null");
        int attempt = 0;
        long backoff = Math.max(1, initialBackoffMillis);
        while (true) {
            attempt++;
            try {
                return action.get();
            } catch (RuntimeException ex) {
                if (attempt >= maxAttempts) {
                    LOGGER.warning("Action failed after " + attempt + " attempts: " + ex.getMessage());
                    throw ex;
                }
                LOGGER.info(String.format("Transient error on attempt %d/%d: %s. Backing off %d ms.", attempt, maxAttempts, ex.getMessage(), backoff));
                try { TimeUnit.MILLISECONDS.sleep(backoff); } catch (InterruptedException ie) { Thread.currentThread().interrupt(); throw new RuntimeException("Interrupted during backoff", ie); }
                backoff = Math.min(backoff * 2, 10_000L);
            }
        }
    }
}
