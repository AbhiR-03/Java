package BasicRecursion;

public class ReverseArray {
    public static void main(String[] args) {
        int[] arr = {1,2,3};
        reversed(arr,0,arr.length-1);
        printArray(arr);
    }
    static void reversed(int[] arr,int start,int end){
        if(start < end){
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            reversed(arr,start+1,end-1);
        }
    }

    static void printArray(int[] arr){
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
    }

}
