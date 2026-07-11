package exception.ex3.exception;

public class connectexxceptionv3 extends networkclientexceptionv3{

    private final String address;

    public connectexxceptionv3(String address, String message) {
        super(message);
        this.address = address;
    }

    public String getAddress() {
        return address;
    }
}
