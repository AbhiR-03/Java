package Static_NonStatic;

public class Test2 {
// main method is entry point and not first executed, if we have static block before main method static block starts executing.
// these blocks are known as 'initializers' to init memory
    static {
        //static block
        System.out.println("I'm static block");
    }
    {
        //non-static block
        System.out.println("I'm non-static block");
    }
    public Test2(){
        System.out.println("I'm constructor");
    }
    public static void main(String[] args) {
        System.out.println("I'm main block");
        // accessing the static variables from Test1 class
//        System.out.println(Test1.num);
//        System.out.println(Test1.pincode);
//        System.out.println(Test1.phn);
        //by default the numbers in 'method area' will get default values of their
        //respective datatype.
        //Test1.message();
    }
}
