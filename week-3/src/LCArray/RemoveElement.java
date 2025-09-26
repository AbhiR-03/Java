package LCArray;

public class RemoveElement {
    public static void main(String[] args) {
        System.out.println(removeElement(new int[] {2,3,2,3},3));
    }

    static int removeElement(int[] arr, int val) {

        if( arr==null || arr.length==0)
            return 0;

        int j = -1;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == val) {
                j = i;
                break;
            }
        }

        for (int i = j+1; i < arr.length; i++) {
            if(arr[i]!=val){
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                j++;
            }
        }

        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
        return j;
    }
}
