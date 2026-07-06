package lang.immutable.address;

public class immutableaddress {
    private final String value;

    public immutableaddress(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @Override
    public String toString() {
        return "address{" +
                "value='" + value + '\'' +
                '}';
    }
}
