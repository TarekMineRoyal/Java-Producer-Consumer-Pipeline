import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.concurrent.BlockingQueue;

public class FileWriterResult implements Runnable {

    private final BlockingQueue<FilePacket> inputQueue;
    private final String outputFilePath;
    private final int expectedStopSignals; // Total number of Consumers

    public FileWriterResult(BlockingQueue<FilePacket> inputQueue, String outputFilePath, int expectedStopSignals) {
        this.inputQueue = inputQueue;
        this.outputFilePath = outputFilePath;
        this.expectedStopSignals = expectedStopSignals;
    }

    @Override
    public void run() {
        System.out.println("[Writer] Started. Waiting for results from " + expectedStopSignals + " consumers...");
        int stopSignalsReceived = 0;

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputFilePath))) {

            while (true) {
                // 1. Get the result (Blocks if queue is empty)
                FilePacket packet = inputQueue.take();

                // 2. Check for Termination
                if (packet.isPoisonPill()) {
                    stopSignalsReceived++;
                    System.out.println("[Writer] Received stop signal " + stopSignalsReceived + "/" + expectedStopSignals);

                    // Only stop if we have received a signal from EVERY consumer
                    if (stopSignalsReceived == expectedStopSignals) {
                        System.out.println("[Writer] All consumers finished. Closing file.");
                        break;
                    }
                    // If we haven't received all signals yet, we continue the loop 
                    // to process data from the remaining live consumers.
                    continue;
                }

                // 3. Write to Disk
                // We write the processed line to the file.
                writer.write(packet.getLine());
                writer.newLine(); // Add a newline character
            }

        } catch (IOException e) {
            System.err.println("[Writer] Disk Error: " + e.getMessage());
        } catch (InterruptedException e) {
            System.err.println("[Writer] Interrupted.");
            Thread.currentThread().interrupt();
        }
    }
}