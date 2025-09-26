package OOPs.Abstraction;

import OOPs.Interfaces.Dell;
import OOPs.Interfaces.Laptop;

public class User {
    public static void main(String[] args) {
        //as for user to hide the implementation we have to use Interface on left side to create object eg:
        Laptop dell = new Dell();
        dell.fingerprint();
        dell.copy();
        dell.fingerprint();
        //to check the above comment ctrl+right click on method()

        //not abstraction - why because ctlr+right-click shows the implementation but above one hides the implementation
        Dell Dell = new Dell();
        Dell.fingerprint();
        Dell.keyboard();
    }
}
