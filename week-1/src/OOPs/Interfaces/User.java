package OOPs.Interfaces;

public class User {
    public static void main(String[] args) {
        HP hp = new HP();
        hp.copy();
        Mac mac = new Mac();
        mac.cut();
        mac.keyboard();
        mac.fingerprint();
        hp.fingerprint();
        Laptop.audio(); //static method can be accessed by globally using interface name.
        //until java7 we've to tell only what to do in interface.
        //in java8 we can also say how to as well.static and default methods
        //in java9 they provided private but it's not useful since it's private we can't access them in other class
        // then why private ? because for code-reusability in interfaces.eg: for default and static method a new feature is need but
        // it's already present as private method which we can reuse now and future as well.
        System.out.println();
        Dell dell = new Dell();
        dell.fingerprint();
        Laptop.audio();
    }
}
