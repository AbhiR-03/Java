package OOPs.AbstractClass;

import OOPs.Interfaces.Laptop;

public abstract class NewFrameworkLaptop implements Laptop {

    public void paste(){
        System.out.println("My new startup laptop can paste too!");
    }

    @Override
    public void cut(){
        System.out.println("I'm new and i can cut");
    }

    public abstract void lightweight();

    public void mouse(){

    }

}
