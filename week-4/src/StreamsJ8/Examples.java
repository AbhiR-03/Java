package StreamsJ8;

import java.util.Arrays;
import java.util.List;

public class Examples {
    public static void main(String[] args) {
        filterAndCollect();
        mapping();
        sorting();
    }

    static void filterAndCollect(){
        List<Integer> numbers = Arrays.asList(1,2,3,4,5,6,7,8,9,10);

        List<Integer> evens = numbers.stream()
                .filter(n -> n % 2 == 0)
                .toList();

        System.out.println(evens);
    }

    static void mapping(){
        List<String> names = Arrays.asList("abhi", "ram");

        List<String> upper = names.stream()
                .map(String::toUpperCase)
                .toList();

        System.out.println(upper); // [ABHI, RAM]
    }

    static void sorting() {
        List<String> names = Arrays.asList("abhi", "ram");
        List<String> sorted = names.stream()
                .sorted()
                .toList();

        System.out.println(sorted);
    }

}
