package THREAD_STUFF;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class HelloThread {
    public static void main(String[] args) throws IOException {
        Path dir = Paths.get("out");
        String fileName = "report.txt";
        Files.createDirectories(dir);
        Files.deleteIfExists(dir.resolve(fileName));
        Files.createFile(dir.resolve(fileName));

        Thread worker1 = new Thread(() -> {
            for (int i = 0; i < 10; i++) {
                System.out.println("I am thread -> " + Thread.currentThread().getName() + " i is " + i);
            }
        }, "worker1");

        Thread worker2 = new Thread(() -> {
            for (int i = 0; i < 10; i++) {
                System.out.println("I am thread -> " + Thread.currentThread().getName() + " i is " + i);
            }
        }, "worker2");

        try {
            worker1.start();
            worker2.start();

            while (worker1.isAlive() || worker2.isAlive()) {
                System.out.println("The status of the workers are -> 1: " + worker1.getState() + " | 2: " + worker2.getState());
            }

            worker1.join();
            worker2.join();
            System.out.println("Final status -> 1: " + worker1.getState() + " | 2: " + worker2.getState());
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}