package Basics;

import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;

public class InputAndOutput {
    public static void main(String[] args) throws IOException {
        //scanner
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        boolean b = sc.nextBoolean();
        byte c = sc.nextByte();
        String d = sc.next();
        float e = sc.nextFloat();

        System.out.println(a+" "+b+" "+c+" "+d+" "+e+" ");

        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        String age = bf.readLine();
        System.out.println(age);
        int x = bf.read();
        System.out.println(x);


        //data input stream
        DataInputStream dis = new DataInputStream(System.in);
        int z = dis.readInt();
        System.out.println(z);
    }
}
