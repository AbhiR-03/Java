package Basics;

public class Patterns {
    public static void main(String[] args) {
//        pattern1(4);
//        pattern2(4);
//        pattern3(4);
//        Pattern3(4);
//        pattern4(4);
//        pattern5(5);
//        pattern6(5);
//        pattern7(5);
//        pattern8(3);
//        pattern9(7);
//        pattern10(5);
        pattern11(5);
    }

    static void pattern1(int n){
        for (int row = 1; row <= n; row++) {
            for (int col = 1; col <= 4; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        System.out.println();
    }

    static void pattern2(int n){
        for (int row = 1; row <= n; row++) {
            for (int col = 1; col <= row; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        System.out.println();
    }

    static void pattern3(int n){
        for (int row = 1; row <= n; row++) {
            for (int col = n; col >= row; col--) {
                System.out.print("* ");
            }
            System.out.println();
        }
        System.out.println();
    }

    static void Pattern3(int n){
        for (int row = 1; row <= n; row++) {
            for (int col = 1; col <= n-row+1; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        System.out.println();
    }

    static void pattern4(int n){
        for (int row = 1; row <= n; row++) {
            for (int col = 1; col <= row; col++) {
                System.out.print(col+" ");
            }
            System.out.println();
        }
        System.out.println();
    }

    static void pattern5(int n){
        for (int row = 1; row <= (2*n) - 1; row++) {
            int TotalColInRow = 0;
            if(row > n)
                TotalColInRow = (2*n) - row;
            else
                TotalColInRow = row;
            for (int col = 1; col <= TotalColInRow; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        System.out.println();
    }

    static void pattern6(int n){
        for (int row = 1; row <= (2*n) - 1; row++) {
            int TotalColInRow = row > n ? 2 * n - row: row;
            int noOfSpaces = n - TotalColInRow;
            for (int s = 1; s <= noOfSpaces; s++) {
                System.out.print(" ");
            }
            for (int col = 1; col <= TotalColInRow; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        System.out.println();
    }

    static void pattern7(int n){
        for (int row = 1; row <=n ; row++) {

            for (int s = 0; s <= n- row; s++) {
                System.out.print("  ");
            }
            for (int col = row; col >= 1; col--) {
                System.out.print(col+" ");
            }
            for (int col = 2; col <=row; col++) {
                System.out.print(col+" ");
            }
            System.out.println();
        }
        System.out.println();
    }
    
    static void pattern8(int n) {
        int OriginalN = n;
        n = 2*n;
        for (int row = 0; row <= n; row++) {
            for (int col = 0; col <= n; col++) {
                int atEveryIndex = OriginalN - Math.min(Math.min(row, col), Math.min(n - row, n - col));
                System.out.print(atEveryIndex + " ");
            }
            System.out.println();
        }
    }

    static void pattern9(int n){
        for (int row = 1; row <= n ; row++) {
            for (int col = n-row; col >= 1 ; col--) {
                System.out.print(row+" ");
            }
            System.out.println();
        }
    }

    static void pattern10(int n){
        int num = 1;
        for (int row = 1; row <= n; row++) {
            for (int col = 1; col <= row; col++) {
                System.out.print(num+" ");
                num++;
            }
            System.out.println();
        }
    }

    static void pattern11(int n){
        for (int row = 1; row <= n; row++) {
            int num;
            if(row%2==0)
                num = 0;
            else
                num = 1;
            for (int col = 1; col <= row; col++) {
                System.out.print(num +" ");
                num = 1 - num;
            }
            System.out.println();
        }
    }

}
