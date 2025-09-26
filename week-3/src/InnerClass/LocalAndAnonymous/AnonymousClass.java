package InnerClass.LocalAndAnonymous;

public class AnonymousClass {
    public static void main(String[] args) {

//instead of extending the class and overriding like line-20, we can just simply do this known as
// AnonymousInnerClass.
        class1 c1 =new class1() {
            public void print() {
                System.out.println("Update print method using AIC");
            }
        };

        c1.show();
        c1.print();
    }
}

class class1{
    public void show(){
        System.out.println("show method is called!!");
    }

    public void print(){
        System.out.println("print method is called!");
    }
}

// problem statement to update the print() method.
class class2 extends class1{
    @Override
    public void print(){
        System.out.println("Updated print method is called");
    }
}



