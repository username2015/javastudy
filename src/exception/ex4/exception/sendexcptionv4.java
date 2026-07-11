package exception.ex3.exception;

public class sendexcptionv3 extends networkclientexceptionv3{

        private final String senddate;

    public sendexcptionv3(String senddate, String message) {
        super(message);
        this.senddate = senddate;
    }

    public String getSenddate() {
        return senddate;
    }
}
