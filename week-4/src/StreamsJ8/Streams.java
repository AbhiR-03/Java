package StreamsJ8;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class Streams {
    public static void main(String[] args) {

        List<String> names = Arrays.asList("Abhi", "Ram", "John");
        Stream<String> stream = names.stream();

        stream.filter(name -> name.startsWith("A"))
                .map(String::toUpperCase);

        List<String> result = names.stream()
                .filter(n -> n.startsWith("A"))
                .map(String::toUpperCase)
                .toList();

        System.out.println(result);
    }
}
