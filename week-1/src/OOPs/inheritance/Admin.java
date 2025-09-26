package OOPs.inheritance;

public class Admin extends Developer{

    public void manage(){
        System.out.println("Manage code");
    }

    public void check(){
        super.read();
    }

    public void read(){
        System.out.println("From Admin");
    }

}
