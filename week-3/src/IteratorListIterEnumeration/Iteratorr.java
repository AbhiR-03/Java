package IteratorListIterEnumeration;

import java.util.ArrayList;
import java.util.Iterator;

public class Iteratorr {
    public static void main(String[] args) {
        ArrayList<Integer> al = new ArrayList<>();
        al.add(1);
        al.add(2);
        Iterator<Integer> i = al.iterator();
        while(i.hasNext()){
            i.next();
            i.remove();
        }
        System.out.println(al);
    }
}
