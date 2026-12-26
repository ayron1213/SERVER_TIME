package THREAD_STUFF;

public class SimpleThread {

    public static void main(String[] args) throws InterruptedException {
        Thread worker1 = new Thread(

                () -> {
                    for(int i = 0; i < 100; i++) {
                        System.out.println("i is " + i);
                    }
                },
                "thread1"
        );

        Thread worker2 = new Thread(

                () -> {
                    for(int i = 0; i < 100; i++) {
                        System.out.println("i is " + i);
                    }
                },
                "thread2"
        );
        worker1.start();
        worker2.start();


        for(int i = 0 ; i < 100; i ++) {
            System.out.println("IN MAIN THREAD RIGHT NOW");
        }

    }




}
