package blanco.sample.batchprocess;

import java.io.IOException;

import blanco.sample.batchprocess.valueobject.Sample2ProcessInput;

/**
 * Process [Sample2Process] interface.
 *
 * Inherit this interface and create a [Sample2Processclass in the [blanco.sample.batchprocess] package to implement the actual batch processing.<br>
 */
interface Sample2Process {
    /**
     * The entry point for intastantiating the class and executing the process.
     *
     * @param input Input parameters for a process.
     * @return Result of the process.
     * @throws IOException If an I/O exception occurs.
     * @throws IllegalArgumentException If an invalid input value is found.
     */
    int execute(final Sample2ProcessInput input) throws IOException, IllegalArgumentException;

    /**
     * Whenever an item is processed in the process, it is called back as a progress report.
     *
     * @param argProgressMessage Message about the item currently processed.
     * @return It is false if you want to continue the process, or it is true  if you want to request to suspend the process.
     */
    boolean progress(final String argProgressMessage);
}
