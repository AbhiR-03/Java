package MultiThreading;

public class Test4MT {
    public static void main(String[] args) {
        //1 extends Thread,2 implements Runnable, 3 Anonymous classes, 4 Lambda functions

        //3 anonymous class
        Runnable r1 = new Runnable() {
            @Override
            public void run() {
                for (int i = 0; i < 10; i++) {
                    System.out.println("Anonymous class running 'run' method" + Thread.currentThread().getName());
                }
            }
        };
        Thread t1 = new Thread(r1,"Thread1");
        t1.start();

        //4 Lambda expressions
        Runnable r2 = () -> {
            for (int i = 0; i < 15; i++) {
                System.out.println("Hello " + Thread.currentThread().getName());
            }
        };
        Thread t2 = new Thread(r2,"Thread2");
        t2.start();

        // for loops kept for checking that they're both running at a time and not running both at a time.
    }
}
