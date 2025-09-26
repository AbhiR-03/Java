package ComparatorComparable;

import java.util.*;

public class TestComparable {
    public static void main(String[] args) {

//        Integer[] arr = {2, 3, 1, 5, 4, 6};
////        Arrays.sort(arr);
////        System.out.println(Arrays.toString(arr));
//
//        List<Integer> list = new ArrayList<>(Arrays.asList(arr));
//        Collections.sort(list);
//        System.out.println(list);



        StudentComparable[] studentComparables = {
                new StudentComparable(29,"sairam",17.f),
                new StudentComparable(21,"abhiram",16.f),
                new StudentComparable(25,"zairam",15.f)
        };


        //Arrays.sort(studentComparables);
        System.out.println(Arrays.toString(studentComparables)); // gives error before implementing comparable in StudentComparable.
        //after implementing sorting doesn't work, because since it's a user defined class we've to define our own login to sort.
        //Both array and collection, works after adding condition to 'compareTo' method.

        List<StudentComparable> studentComparableList = new ArrayList<>(Arrays.asList(studentComparables));
        Collections.sort(studentComparableList);
        System.out.println(studentComparableList);

    }
}
