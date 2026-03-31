package org.opendataloader.pdf.entities;

/**
 * Represents the outcome of a single PDF file processing operation.
 *
 * Use the static factory methods {@link #success(String)} and
 * {@link #failure(String, Exception)} to create instances.
 */
public class ProcessingResult {

    private final String inputPath;
    private final boolean success;
    private final Exception error; // null on success, always set on failure

    private ProcessingResult(String inputPath, boolean success, Exception error) {
        this.inputPath = inputPath;
        this.success = success;
        this.error = error;
    }

    /**
     * Creates a result representing a successful processing operation.
     *
     * @param inputPath the path of the successfully processed file
     * @return a successful {@link ProcessingResult}
     */
    public static ProcessingResult success(String inputPath) {
        return new ProcessingResult(inputPath, true, null);
    }

    /**
     * Creates a result representing a failed processing operation.
     *
     * @param inputPath the path of the file that failed to process
     * @param error     the exception that caused the failure
     * @return a failed {@link ProcessingResult}
     */
    public static ProcessingResult failure(String inputPath, Exception error) {
        return new ProcessingResult(inputPath, false, error);
    }

    /**
     * @return the path of the file that was processed
     */
    public String getInputPath() { return inputPath; }

    /**
     * @return {@code true} if processing succeeded
     */
    public boolean isSuccess() { return success; }

    /**
     * @return {@code true} if processing failed
     */
    public boolean isFailure() { return !success; }

    /**
     * Returns the exception that caused the failure, or {@code null} if processing succeeded.
     * Always check {@link #isFailure()} before calling this method.
     *
     * @return the error, or {@code null} on success
     */
    public Exception getError() { return error; }
}
