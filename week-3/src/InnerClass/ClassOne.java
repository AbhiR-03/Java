package InnerClass;

public class ClassOne {
    public static void main(String[] args) {
        System.out.println("I'm main");
    }
    //inner class
    class two{}
    public class three{}
    private class four{}
    protected class five{}

    static class six{}
    abstract class seven{}
    final class eight{}

    public class nine{
        public static void main(String[] args) {
            System.out.println("I'm class nine's main method!!!");
        }
    }

}

//public class ClassTwo{    --> not inner class
// .java file can have only one public class
//}

class notmain{
    public static void main(String[] args) {
        System.out.println("I'm not main");
    }
}
