package Static_NonStatic;

public class Test3 {
    //static content loads only one time,no matter how many times we run.
    static int number;
    static {
        System.out.println("I'm static block");
        number = 1; //we've to declare variables in static block only,else they'll be loaded every time we create object.
        //initializing static content in static block saves memory by loading only once.
    }
    {
        System.out.println("I'm non-static block");
    }
    public Test3() {
        System.out.println("I'm constructor");
    }
    public static void main(String[] args) {
        System.out.println("I'm main method");
        Test3 t1 = new Test3();
        Test3 t2 = new Test3();
        Test3 t3 = new Test3();
        Test3 t4 = new Test3();
        Test3 t5 = new Test3();
        //every program starts with 'main'
        // but if we've static blocks they'll be initialized first and ran before 'main'.
    }

}
