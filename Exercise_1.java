public class Exercise_1 {

    public static void main(String[] args) {
        int coreCount = Runtime.getRuntime().availableProcessors();
        System.out.println("Available logical processors: " + coreCount);

        long totalIterations = coreCount * 10_000_000L;
        runExperiment(1, totalIterations);
        runExperiment(coreCount, totalIterations);
    }

    public static void runExperiment(int threadCount, long totalIterations) {
        Thread[] threads = new Thread[threadCount];
        long workPerThread = totalIterations / threadCount;
        long startTime = System.currentTimeMillis();
        for (int i = 0; i < threadCount; i++) {
            long start = i * workPerThread;
            long end;
            if (i == threadCount - 1) {
                end = totalIterations;
            } else {
                end = start + workPerThread;
            }
            threads[i] = new Thread(new MathTask(i, start, end));
            threads[i].start();
        }

        for (int i = 0; i < threadCount; i++) {
            try {
                threads[i].join();
            } catch (InterruptedException e) {
                System.out.println("Thread was interrupted.");
            }
        }
        long endTime = System.currentTimeMillis();
        System.out.println("Threads used: " + threadCount);
        System.out.println("Time taken: " + (endTime - startTime) + " ms");
        System.out.println("----------------------------");
    }
}

class MathTask implements Runnable {

    private int threadId;
    private long start;
    private long end;

    public MathTask(int threadId, long start, long end) {
        this.threadId = threadId;
        this.start = start;
        this.end = end;
    }

    @Override
    public void run() {
        long sum = 0;
        for (long i = start; i < end; i++) {
            sum += i * i * i + i * threadId;
        }
        System.out.println("Thread " + threadId + " finished. Sum = " + sum);
    }
}