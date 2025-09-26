package Basics;

import java.util.Scanner;

public class Switch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        byte day = sc.nextByte();
        switch (day){
            case 1:
                System.out.println("born");
                break;
            case 127:
                System.out.println("dead");
        }
    }
}
