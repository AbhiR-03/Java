package InnerClass;

//static-inner class
public class Tester {
    public static void main(String[] args) {
        Test1 test1 = new Tester.Test1();
        test1.abc();
    }

    public static class Test1{
        public void abc(){
            System.out.println("abc");
        }
    }

}
