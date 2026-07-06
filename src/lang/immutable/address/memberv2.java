package lang.immutable.address;

public class memberv2 {
    private String name;
    private immutableaddress address;

    public immutableaddress getAddress() {
        return address;
    }

    public void setAddress(immutableaddress address) {
        this.address = address;
    }

    public memberv2(String name, immutableaddress address) {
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
