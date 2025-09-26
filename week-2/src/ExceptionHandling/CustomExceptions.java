package ExceptionHandling;

public class CustomExceptions {
    public static void main(String[] args) throws Exception {
        //first();
        loginException();
    }

    static void loginException() throws LogInException {
        try{
            System.out.println(1/0);
            //imagine we're logging in.
        }catch (ArithmeticException le){
            throw new LogInException("Login has failed,enter correct credentials.");
        }
    }

    static void first(){
        try{
            System.out.println(3/0);
        }catch (ArithmeticException e){
            throw new ArithmeticException("don't divide any n.o by 0"); //custom exception
        }
    }
}
