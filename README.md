# Java Producer-Consumer Pipeline

A multi-threaded file processing pipeline implemented in Java using the Producer-Consumer pattern. This project demonstrates high-throughput text processing using `BlockingQueue` for synchronization and a "Poison Pill" strategy for graceful shutdown.

## 📌 Overview
This application reads a large text file, processes it concurrently using multiple threads, and writes the results to a single output file. It is designed to handle large datasets (tested with 10 million lines) without memory overflows or race conditions.

### Architecture
The system consists of 3 stages connected by 2 Blocking Queues:



1.  **Producer (1 Thread):** Reads lines from `input.txt` and pushes them to `Queue 1`.
2.  **Processors (N Threads):** Consume from `Queue 1`, process the text (e.g., String Reversal), and push results to `Queue 2`.
3.  **Writer (1 Thread):** Consumes from `Queue 2` and writes to `output.txt`.

## 🛠 Key Architectural Decisions

### 1. Data Structures: `ArrayBlockingQueue`
We used `ArrayBlockingQueue` with a fixed capacity (100 items) instead of `ConcurrentLinkedQueue`.
* **Why?** This provides implicit **Backpressure**. If the Consumers are slow, the queue fills up, and the Producer is forced to block (wait) rather than exhausting the system's RAM by reading the whole file at once.

### 2. Termination Strategy: The "N-Poison Pills"
To safely shut down multiple threads without using "busy waiting" or arbitrary timeouts:
* **Producer:** When the file ends, it sends **N** Poison Pills (special termination objects) into Queue 1 (where N = number of Consumers).
* **Consumers:** Each Consumer reads until it finds a Pill, then shuts down. Before dying, it forwards a *new* Pill to Queue 2 to notify the Writer.
* **Writer:** Counts the Pills received in Queue 2. It only closes the file when it has received exactly N stop signals, ensuring no data is lost in the pipeline.

### 3. The Wrapper Class (`FilePacket`)
We use a wrapper class `FilePacket` to encapsulate the data. This prevents "magic string" collisions (e.g., if the text file contained the word "STOP", it won't accidentally kill the program).

## 🚀 How to Run

### Prerequisites
* Java Development Kit (JDK) 8 or higher.

### Steps
1.  **Compile the code:**
    ```bash
    javac *.java
    ```

2.  **Generate Test Data:**
    Run the generator to create a dummy `input.txt` (defaults to 100k or 10M lines depending on config).
    ```bash
    java DataGenerator
    ```

3.  **Run the Pipeline:**
    ```bash
    java PipelineSimulation
    ```

4.  **Verify Output:**
    Check `output.txt` for the processed results.
    ```bash
    wc -l input.txt output.txt
    # Both counts should match exactly.
    ```
