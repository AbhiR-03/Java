package InnerClass.LocalAndAnonymous;

public class OuterClass {
    public static void main(String[] args) {
        int salary = 120000;
        // A a = new A(); this line should be only after class defined, creating obj
        // before the class doesn't make sense to java.
        class A{
            public void print(){
                System.out.println("Salary is:"+salary);
            }
        }
        A a = new A();
        a.print();
        
        //public/protected/private class B{}; not available
        abstract class B{};
        final class C{};


    }

    //local class can also be created in constructor also
    public OuterClass(){
        class D{};
    }


}
