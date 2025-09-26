package OOPs.Polymorphism;

public class User {
    public static void main(String[] args) {

        SkyBags skbag = new SkyBags() {
            @Override
            public int zips() {
                return super.zips();
            }

            @Override
            public boolean leather() {
                return super.leather();
            }
        };

        System.out.println(skbag.leather());
        System.out.println(skbag.zips());

        TommyHilfiger th = new TommyHilfiger();
        System.out.println(th.zips());
        System.out.println(th.leather());

    }
}
