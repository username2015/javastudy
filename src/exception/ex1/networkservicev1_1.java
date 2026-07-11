package exception.ex0;

public class networkservicev0 {
    public void sendmessage(String data){
        String address = "http://example.com";
        networkclientv0 client = new networkclientv0(address);

        client.connect();
        client.send(data);
        client.disconnect();
    }
}
