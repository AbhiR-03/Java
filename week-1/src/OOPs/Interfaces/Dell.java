package OOPs.Interfaces;

public class Dell implements Laptop{
    @Override
    public void copy() {
        System.out.println("hey dell can copy");
    }

    @Override
    public void paste() {
        System.out.println("hey dell can paste");
    }

    @Override
    public void cut() {
        System.out.println("hey dell can cut");
    }

    @Override
    public void keyboard() {
        System.out.println("hey dell have standard keyboard");
    }
}
