package OOPs.Interfaces;

//business doc of laptop that should be followed by vendors
public interface Laptop {

    public void copy();
    public void paste();
    public void cut();
    public void keyboard();

    default void fingerprint(){
        audio(); //we can call static methods into default but can't call static methods in non-static methods
        System.out.println("i;m necessary");
        reUse();
    }
    static void audio(){
        commoncode();
        System.out.println("Providing audio is want");
    }
    private void reUse(){
        System.out.println("I'm here to re-use in this interface only, in other method(default),not static because we can't put non-static in static method" +
                ",but if you want to use in static method,'private static void CommonCode()' ");
    }

    private static void commoncode(){
        System.out.println("I'm usable in static methods as well");
    }

}
