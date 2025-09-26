package OOPs.Polymorphism;
//method overloading
public class Calculations {

    public void add(int a,int b){
        System.out.println(a+b);
    }

    //same name different datatypes
    //same name order of datatypes different

    public void add(float a,float b){
        System.out.println(a-b);
    }

    public static void main(String[] args) {
        Calculations cal = new Calculations();
        cal.add(1.2f,12.3f);
        cal.add(1,2);
    }

}
