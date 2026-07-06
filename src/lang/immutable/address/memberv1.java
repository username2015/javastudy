package lang.immutable.address;

public class memberv1 {
    private String name;
    private address address;

    public address getAddress() {
        return address;
    }

    public memberv1(String name, address address) {
        this.name = name;
        this.address = address;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "memberv1{" +
                "name='" + name + '\'' +
                ", address=" + address +
                '}';
    }
}
