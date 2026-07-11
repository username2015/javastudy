package exception.ex1;


public class networkservicev1_1 {
    public void sendmessage(String data){
        String address = "http://example.com";
        networkclientv1 client = new networkclientv1(address);
        client.initerror(data);//추가

        client.connect();
        client.send(data);
        client.disconnect();
    }
}
