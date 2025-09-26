package OOPs.Interfaces;

public class HP implements Laptop{
    @Override
    public void copy() {
        System.out.println("hey hp can copy");
    }

    @Override
    public void paste() {
        System.out.println("hey hp can paste");
    }

    @Override
    public void cut() {
        System.out.println("hey hp can cut");
    }

    @Override
    public void keyboard() {
        System.out.println("hey hp have keyboard");
    }

    public void portable(){
        System.out.println("Hp is portable too");
    }

    public void fingerprint(){
        System.out.println("i'm providing fingerprint");
    }
}
