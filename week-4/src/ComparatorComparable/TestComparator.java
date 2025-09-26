package ComparatorComparable;

import java.util.Arrays;
import java.util.Comparator;

public class TestComparator {
    public static void main(String[] args) {

        /*
        Comparator<Integer> comparator = new Comparator<Integer>() {
            @Override
            public int compare(Integer x, Integer y) {
                return (x < y) ? 1 : ((x == y) ? 0 : -1);
            }
        };
        */

        Integer[] arr = {2,3,1,4};

        Comparator<Integer> comp = (Integer x,Integer y) -> (x < y) ? 1 : ((x==y) ? 0 : -1);
        Arrays.sort(arr,comp);
        System.out.println(Arrays.toString(arr));


    }
}
