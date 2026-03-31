package org.opendataloader.pdf.entities;

public class ProcessingResult {
    private final String inputPath;
    private final boolean success;
    private final Exception error;

    private ProcessingResult(String inputPath, boolean success, Exception error) {
        this.inputPath = inputPath;
        this.success = success;
        this.error = error;
    }

    public static ProcessingResult success(String inputPath) {
        return new ProcessingResult(inputPath, true, null);
    }

    public static ProcessingResult failure(String inputPath, Exception error) {
        return new ProcessingResult(inputPath, false, error);
    }

    public String getInputPath() { return inputPath; }
    public boolean isSuccess()   { return success; }
    public boolean isFailure()   { return !success; }
    public Exception getError()  { return error; }
}
