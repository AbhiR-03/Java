package Static_NonStatic;
import java.util.Random;

public class Test1 {
    static int num;
    static int phn = 91;
    static int pincode;
    public static void main(String[] args) {
        Test1 t1 = new Test1();
        t1.num = new Random().nextInt();
        System.out.println(t1.num);
        Test1 t2 = new Test1();
        t2.num = new Random().nextInt();
        System.out.println(t2.num);
        Test1 thePhn = new Test1();
        thePhn.phn = 21;
        System.out.println(thePhn.phn);
        System.out.println(Test1.phn); // accessing the static way
        Test1.pincode = 500029; //assinging the static way
        System.out.println(pincode);
    }

    public static void message(){
        System.out.println("Hey i'm from Test1 and am static");
    }
}
