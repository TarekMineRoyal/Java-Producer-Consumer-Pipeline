import java.util.concurrent.BlockingQueue;

public class StringProcessor implements Runnable {

    private final BlockingQueue<FilePacket> inputQueue;
    private final BlockingQueue<FilePacket> outputQueue;

    public StringProcessor(BlockingQueue<FilePacket> inputQueue, BlockingQueue<FilePacket> outputQueue) {
        this.inputQueue = inputQueue;
        this.outputQueue = outputQueue;
    }

    @Override
    public void run() {
        try {
            while (true) {
                // 1. Get data (Blocks if Queue 1 is empty)
                FilePacket packet = inputQueue.take();

                // 2. Check for Termination Signal
                if (packet.isPoisonPill()) {
                    // We received a pill from the Producer.
                    // We must forward a pill to the Writer so it knows we are done.
                    outputQueue.put(new FilePacket(true));

                    System.out.println("[Consumer-" + Thread.currentThread().getId() + "] Received poison pill. Stopping.");
                    break; // Exit the loop
                }

                // 3. The Actual Work (Processing)
                // Example: Reversing the string
                String originalText = packet.getLine();
                String processedText = new StringBuilder(originalText).reverse().toString();

                // 4. Send result to next stage (Blocks if Queue 2 is full)
                outputQueue.put(new FilePacket(processedText));
            }

        } catch (InterruptedException e) {
            System.err.println("[Consumer] Interrupted.");
            Thread.currentThread().interrupt();
        }
    }
}