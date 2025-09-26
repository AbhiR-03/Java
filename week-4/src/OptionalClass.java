import java.util.Optional;

public class OptionalClass {
    // this is used to avoid NPE-NullPointerException
    public static void main(String[] args) {
        Optional<String> name =  getName(1);
        //but what's the usecase, we can use methods on 'name.'
        if(name.isPresent())
            System.out.println(name.get());
    }

    /* Instead of this, return in Optional<String>
     static String getName(int id){
        String name = "abhi";
        return name;
    }
     */

     static Optional<String> getName(int id){
        String name = "abhi";
        return Optional.of(name);
    }
}
