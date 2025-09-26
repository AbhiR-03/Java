package ExceptionHandling;

import java.io.*;

public class HandleMultipleExcep {
    public static void main(String[] args) throws Exception{
        //Try with Resources.

        // instead of writing multiple IOExce,..... we can write single as Excep/Throwable which are super class.
        // when we open File related resources that are supposed to close to avoid memory leak we can pass them in try(..){}
        //they'll automatically apply '.close'
//we can only pass those resources in 'try(....)', which will implement 'AutoClosable'
        File file = new File("./sample.txt");
        try (
                FileReader fr = new FileReader(file);
                FileInputStream fis = new FileInputStream(file);
                InputStreamReader isr = new InputStreamReader(fis);
                BufferedReader br = new BufferedReader(isr);
                ){
            System.out.println("using file operations");
        }catch (FileNotFoundException e1){ //multiple catch blocks.
            e1.printStackTrace();
        } //multiple catch, multiple try-catch ok
        //multiple try - not ok.
        catch (ArrayIndexOutOfBoundsException e2){
            System.err.println("please use index within the range");
            e2.printStackTrace();
        }
       catch (NumberFormatException | NullPointerException e3){
           System.out.println(e3.getMessage());
       }

        // in one scenario finally{} block doesn't execute: when we use system.exit() because this destroys the thread.
        // everything runs on threads in java. After system.exit() nothing runs.
    }
}
