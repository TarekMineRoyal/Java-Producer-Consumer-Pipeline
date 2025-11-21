import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.concurrent.BlockingQueue;

public class Producer implements Runnable {

    private final BlockingQueue<FilePacket> outputQueue;
    private final String inputFilePath;
    private final int consumerCount; // We need this to know how many pills to send

    public Producer(BlockingQueue<FilePacket> outputQueue, String inputFilePath, int consumerCount) {
        this.outputQueue = outputQueue;
        this.inputFilePath = inputFilePath;
        this.consumerCount = consumerCount;
    }

    @Override
    public void run() {
        System.out.println("[Producer] Started reading file: " + inputFilePath);

        // Try-with-resources ensures the file closes automatically even if we crash
        try (BufferedReader br = new BufferedReader(new FileReader(inputFilePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                // 1. Wrap the raw data
                FilePacket packet = new FilePacket(line);

                // 2. Put in queue (Blocks here if queue is full)
                outputQueue.put(packet);
            }

            System.out.println("[Producer] Finished reading file. Starting shutdown sequence...");

            // 3. The "N-Pills" Strategy
            // We must send one pill for EACH consumer.
            for (int i = 0; i < consumerCount; i++) {
                outputQueue.put(new FilePacket(true)); // true = this is a poison pill
            }

            System.out.println("[Producer] All " + consumerCount + " poison pills sent. Terminating.");

        } catch (IOException e) {
            System.err.println("[Producer] Error reading file: " + e.getMessage());
        } catch (InterruptedException e) {
            System.err.println("[Producer] Interrupted while waiting to put to queue.");
            Thread.currentThread().interrupt(); // Restore the interrupt flag
        }
    }
}