package lang.immutable.address;

public class address {
    private String value;

    public address(String value) {
        this.value = value;
    }

    public void setValue(String value) {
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
