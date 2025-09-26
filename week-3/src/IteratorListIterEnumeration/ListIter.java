package IteratorListIterEnumeration;

import java.util.ArrayList;
import java.util.ListIterator;

public class ListIter {
    public static void main(String[] args) {

        ArrayList<Integer> al = new ArrayList<>();
        al.add(12);
        al.add(32);
        al.add(21);
        al.add(23);

        ListIterator<Integer> li = al.listIterator();
        System.out.println("---->");
        while(li.hasNext())
            System.out.println(li.next());
        System.out.println("<----");
        while(li.hasPrevious())
            System.out.println(li.previous());

        li.add(99);
        System.out.println(al);

    }
}
