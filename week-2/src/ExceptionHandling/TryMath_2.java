package ExceptionHandling;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class TryMath_2 {
    public static void main(String[] args) {
        withthrow();
    }

    static void trycatchfinally(){
        System.out.println("start");
        int a = 32;
        int res=0;
        try{
            res = a / 0;
            System.out.println(res);
        }catch (ArithmeticException ae){
            System.out.println(ae.toString());
            System.out.println("am from catch block");
        }
        finally {
            System.out.println("I'm going to print no matter what!");
            System.out.println(res);
        }
        System.out.println("end");
    }

    static void withthrow(){
        System.out.println("start");
        try{
            System.out.println(4/0);
        }catch (ArithmeticException ae){
            System.out.println(ae.toString());
            throw ae; //this is thrown to java, and java stops the execution of program.
            // try-->catches-->throws-back-to-java -->finally(optional)
            //we cant write anything after 'throw' block like 'return' both says -unreachable code.
        }
        finally {
            System.out.println("print no matter what");
        }
        System.out.println("end");
    }

    static void withthrows() throws FileNotFoundException{
        //this is checked exception tells us to handle exception,we can do by 'try-catch - FileNotFoundException' - handled by user
        // or 'throws' handled by java. we can handle multiple exceptions using throws.
        File file = new File("D:/resume.docx");
        FileInputStream fis = new FileInputStream(file);
        System.out.println("start");
        try{
            System.out.println(4/0);
        }catch (ArithmeticException ae){
            System.out.println(ae.toString());
            throw ae; //this is thrown to java, and java stops the execution of program.
            // try-->catches-->throws-back-to-java -->finally(optional)
            //we cant write anything after 'throw' block like 'return' both says -unreachable code.
        }
        finally {
            System.out.println("print no matter what");
        }
        System.out.println("end");
    }

}
