package MultiThreading;

public class TestMT {
    public static void main(String[] args) {
        /*
        System.out.println("Checking the first thread!!!");
        System.out.println(Thread.currentThread());
        System.out.println(Thread.currentThread().getName());
        System.out.println(Thread.currentThread().getId());
        System.out.println(Thread.activeCount());
        System.out.println(Thread.getAllStackTraces());
        System.out.println(Thread.currentThread().getPriority());
         */

        Thread t1 = new Thread();
        t1.start();
        System.out.println(Thread.activeCount());
    }
}