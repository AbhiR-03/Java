package ExceptionHandling;

public class Math_1 {
    public static void main(String[] args) {
//        System.out.println("program start");
//        int x = 21;
//        int y = x / 0;
//        System.out.println(y);
//        System.out.println("program end"); //doesn't print

/*
the piece of code which exception us error should be placed in try{}.
but to place in try{} block we need to identify which throws exception.to do so read error:
stacktrace
exception name - java.lang.ArithmeticException
exception message - : / by zero
line n.o - ExceptionHandling.Math.main(Math.java:7)
info - read from bottom to top.
*/

        method1(); //read error

/* end no output - stops the program if exception seen
this is why need exception handling: which means the exceptions should be manually written by dev.else
java will give its default exceptions, by this we can take control of Excep from java.
 */
    }

    static void method1(){
        method2();
    }

    static void method2(){
        System.out.println(32/0);
    }
}
