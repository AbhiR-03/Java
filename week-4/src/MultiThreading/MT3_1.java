package MultiThreading;

public class MT3_1 {
    public static void main(String[] args) throws Exception {
        //relate with house construction bricks unloading by workers, workers = threads
        BrickDiary bd = new BrickDiary();
        Runnable r1 = () -> {
            for (int i = 0; i < 10000; i+=50) {
                //unloading 50 bricks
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

        t1.join();  //We'll get output correct after using .join(). but everytime we run we get different answers.
                    // This is the problem in MT known as 'Race condition'.

/* race condition eg: lets say I've noted 100 bricks loaded,2 workers have came to me and told 50 bricks unloaded.
   since both of them are telling brickCount at a time, I got confused and instead of updating worker1(50) worker2(50)
   i updated count as 50 only. Next time 3 workers unloaded and 3 of them updated at a time confused again.
   To solve the problem, worker2 have to update brickCount after worker1 has updated. Which means only one should
   update the value at a single time. SO this process is called 'SYNCHRONIZATION'.
   THIS is called RACE condition because the workers are updating the brickCount in hurry.
   Due to this brickCount is lost, in real life we're losing data.
*/
        t2.join();
        t3.join();
        System.out.println(bd.brickCount); //we'll get output as 0 before using ' .join() '
    }
}

class BrickDiary {
    int brickCount = 0;
    public void incrementBrickCount(){ //worker informs us for every 50 bricks unloaded
        brickCount = brickCount + 50;
    }
}
