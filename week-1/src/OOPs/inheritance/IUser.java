package OOPs.inheritance;

public class IUser implements IAdmin{

    @Override
    public void manage() {
        System.out.println("IManaging");
    }

    @Override
    public void write() {
        System.out.println("IWriting");
    }

    @Override
    public void read() {
        System.out.println("IReading");
    }

    public static void main(String[] args) {
        IUser iUser = new IUser();
        iUser.manage();
        iUser.write();
        iUser.read();
    }
}
