package IteratorListIterEnumeration;

import java.util.Enumeration;
import java.util.Properties;
import java.util.Stack;

public class Enumerationn {
    public static void main(String[] args) {

        Stack<String> stack = new Stack<>();
        stack.add("abhi");
        stack.add("ram");
        stack.add("rampally");

        Enumeration<String> e = stack.elements();
        while(e.hasMoreElements()){
            System.out.println(e.nextElement());
        }

        System.out.println();

        Properties prop = new Properties();
        //key,value
        prop.setProperty("url","localhost");
        prop.setProperty("port","5000");
        Enumeration<Object> enumer = prop.elements();
        while(enumer.hasMoreElements())
            System.out.println(enumer.nextElement());   //gets only values
    }

}
