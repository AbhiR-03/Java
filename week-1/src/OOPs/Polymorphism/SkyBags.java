package OOPs.Polymorphism;

public abstract class SkyBags implements Bag{
    @Override
    public int zips() {
        int Nzips = 4;
        return Nzips;
    }

    @Override
    public boolean leather() {
        return false;
    }
}
