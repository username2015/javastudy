package exception.ex2;

public class networkservicev2_1 {
    public void sendmessage(String data) throws networkclientexceptionv2 {
        String address = "http://example.com";
        networkclientv2 client = new networkclientv2(address);
        client.initerror(data);//추가

        client.connect();
        client.send(data);
        client.disconnect();
    }
}
