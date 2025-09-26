package GarbageCollector;

public class Test {

    public void finalize(){  //deprecated but working.
        System.out.println("calling finalize method"); //outputs 3 times because 2-unreferenced objects 1 anonymous object.
    }

    public static void main(String[] args) {
        //un-used,un-referenced,anonymous objects
        Test t1 = new Test();
        t1 = null; // to make object as unreferenced point to null - method1
        Test t2 = new Test(); //not null
        Test t3 = new Test();
        t3 = t2;  // to make object as unreferenced point to null - method2
        new Test(); //anonymous object
        System.gc();
    }
}
