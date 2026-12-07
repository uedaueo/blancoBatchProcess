package blanco.sample.batchprocess;

/**
 * Used if an exception occurs in batch process. blancoBatchProcess exception.
 */
@SuppressWarnings("serial")
public class BlancoBatchProcessException extends RuntimeException {
    /**
     * Constructs an exception without a detailed message.
     */
    public BlancoBatchProcessException() {
        super();
    }

    /**
     * Constructs an exception with a specified detailed message.
     *
     * @param message The detailed message.
     */
    public BlancoBatchProcessException(final String message) {
        super(message);
    }

    /**
     * Constructs an exception with a specified detailed message and cause.
     *
     * @param message The detailed message.
     * @param cause The cause.
     */
    public BlancoBatchProcessException(final String message, final Throwable cause) {
        super(message, cause);
    }

    /**
     * Constructs an exception with a specified cause.
     *
     * @param cause The cause.
     */
    public BlancoBatchProcessException(final Throwable cause) {
        super(cause);
    }
}
