import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class PipelineSimulation {

    // Configuration
    private static final int NUM_CONSUMERS = 3;
    private static final int QUEUE_CAPACITY = 100;

    public static void main(String[] args) {
        // 1. Create the Communication Channels (Queues)
        // Q1: Producer -> Consumers
        BlockingQueue<FilePacket> queue1 = new ArrayBlockingQueue<>(QUEUE_CAPACITY);

        // Q2: Consumers -> Writer
        BlockingQueue<FilePacket> queue2 = new ArrayBlockingQueue<>(QUEUE_CAPACITY);

        System.out.println("--- Starting Pipeline ---");

        // 2. Create and Start the Producer
        // We pass 'NUM_CONSUMERS' so it knows how many Pills to send later.
        Thread producer = new Thread(new Producer(queue1, "input.txt", NUM_CONSUMERS));
        producer.start();

        // 3. Create and Start Multiple Consumers
        for (int i = 0; i < NUM_CONSUMERS; i++) {
            Thread consumer = new Thread(new StringProcessor(queue1, queue2));
            consumer.start();
        }

        // 4. Create and Start the Single Writer
        // It also needs to know NUM_CONSUMERS so it knows how many "Stop Signals" to count.
        Thread writer = new Thread(new FileWriterResult(queue2, "output.txt", NUM_CONSUMERS));
        writer.start();
    }
}