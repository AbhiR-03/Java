package MultiThreading;

//Solving problem with synchronization.
// The method where we're performing operations should be specified as synchronized. - that's it.
public class MT3_2 {
    public static void main(String[] args) throws Exception {
        BrickDiaryBook bd = new BrickDiaryBook();
        Runnable r1 = () -> {
            for (int i = 0; i < 10000; i+=50) {
                bd.incrementBrickCount();
            }
        };

        Runnable r2 = () -> {
            for (int i = 0; i < 10000; i+=50) {
                bd.incrementBrickCount();
            }
        };

        Runnable r3 = () -> {
            for (int i = 0; i < 10000; i+=50) {
                bd.incrementBrickCount();
            }
        };

        //workers
        Thread t1 = new Thread(r1);
        Thread t2 = new Thread(r2);
        Thread t3 = new Thread(r3);

        t1.start();
        t2.start();
        t3.start();

        t1.join();
        t2.join();
        t3.join();
        System.out.println(bd.brickCount);
        System.out.println(bd.brickCount2);
    }
}

class BrickDiaryBook {
//    int brickCount = 0;
//    int brickCount2 = 0;

    //synchronized method
/*    public synchronized void incrementBrickCount(){
        brickCount = brickCount + 50;
        brickCount2 += 50;
    }
 */

    //synchronized block - watch difference
/*    public void incrementBrickCount(){
        synchronized (this){ //same class object - this
            brickCount+=50;
        }
        brickCount2+=50; //not synchronized so you get different and wrong value everytime you run
    }
 */

    //volatile keyword - not synchronized so wrong data everytime you run.
    volatile int brickCount = 0;
    volatile int brickCount2 = 0;
    public synchronized void incrementBrickCount(){
        brickCount = brickCount + 50;
        brickCount2 += 50;
    }


}