public class Exercise_2 {
    public static void main(String[] args) {
        SharedResource resource = new SharedResource();
        Thread producer = new Thread(new Producer(resource));
        Thread consumer = new Thread(new Consumer(resource));

        consumer.start();
        producer.start();
        try {
            producer.join();
            consumer.join();
        } catch (InterruptedException e) {
            System.out.println("Main thread was interrupted.");
        }
        System.out.println("Program finished.");
    }
}

class SharedResource {
    private int value;
    private boolean bChanged = false;
    public synchronized void set(int value) {
        while (bChanged) {
            try {
                wait();
            } catch (InterruptedException e) {
                System.out.println("Producer was interrupted.");
            }
        }
        this.value = value;
        bChanged = true;
        System.out.println("Producer produced: " + value);
        notify();
    }

    public synchronized int get() {
        while (!bChanged) {
            try {
                wait();
            } catch (InterruptedException e) {
                System.out.println("Consumer was interrupted.");
            }
        }
        bChanged = false;
        System.out.println("Consumer consumed: " + value);
        notify();
        return value;
    }
}

class Producer implements Runnable {
    private SharedResource resource;
    public Producer(SharedResource resource) {
        this.resource = resource;
    }
    @Override
    public void run() {
        for (int i = 1; i <= 10; i++) {
            resource.set(i);
            try {
                Thread.sleep(300);
            } catch (InterruptedException e) {
                System.out.println("Producer sleep interrupted.");
            }
        }
    }
}

class Consumer implements Runnable {
    private SharedResource resource;
    public Consumer(SharedResource resource) {
        this.resource = resource;
    }
    @Override
    public void run() {
        for (int i = 1; i <= 10; i++) {
            resource.get();
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println("Consumer sleep interrupted.");
            }
        }
    }
}