package MultiThreading;

public class Test3MT {
    public static void main(String[] args) {
        Test test = new Test();
        Thread t1 = new Thread(test,"test-thread");
        System.out.println("Thread name: "+t1.currentThread().getName());
        t1.start();
        //OR
        test.run();

        Testing testing = new Testing();
        testing.start();
        testing.run();
    }
}

class Test implements Runnable{
    @Override
    public void run() {
        System.out.println("TestComparable class implemented Runnable, way 2 of creating threads!!");
    }
}

class Testing extends Thread implements Runnable{
    @Override
    public void run(){
        System.out.println("Checking where am coming from!!");
    }
}
