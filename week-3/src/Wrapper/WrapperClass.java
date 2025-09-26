package Wrapper;

import java.util.ArrayList;

public class WrapperClass {
    public static void main(String[] args) {

        /*

        why java is not pure OOP ? why introduced primitives ? because if everything is object it'll reduce the
        performance.

        java introduced wrapper class for pure OOP and collections should only store objects using wrapper classes.
        wrapper class will wrap around the primitive type of data, so it's called wrapper class.

        byte  --> Byte(Primitive - first word capital)
        short
        int
        long               ------------- primitives ------------
        double
        char
        boolean
        float
         */

        int z = 12;
        Integer a = new Integer(z); //wrapping the primitive data
        System.out.println(a);

        //deprecated
        Integer i = new Integer(1); //boxing - deprecated
        Integer j = Integer.valueOf(10); //boxing - not_deprecated
        System.out.println(i);
        Integer r = z; //auto-boxing

        int jj = j.intValue(); //unboxing
        System.out.println(jj);
        int ii = i; //auto_unboxing
        System.out.println(i);


        ArrayList<Integer> al = new ArrayList<>();
        al.add(12); //auto-boxing
        al.add(Integer.valueOf(21));

        int y = al.get(0); //auto-unbox


        String age = "22";
        int agee = Integer.getInteger(age); //returns wrapper class instance.
        int ageee = Integer.parseInt(age); //returns primitive data.
        System.out.println(agee);

    }
}
