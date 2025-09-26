package Static_NonStatic;

public class Test4 {
    public static void main(String[] args) {
        //print();
        //this gives error because if it's non-static and memory haven't allocated the 'print()' method.
        //but by default 'main' method got allocated memory to it.and in allocated memory we've non-static method
        //whose memory not allocated then it throws error.

        //to overcome error create object.-1
        new Test4().print();
        //or make method static
        prints();

        // so we cant call non-static content to static method but in static we can call non-static
        //y because we can call memory allocated methods in not allocated, viceversa not possible.
    }

    public void print(){
        System.out.println("i print");
        main(null);
    }

    public static void prints(){
        System.out.println("i prints");
    }
}
