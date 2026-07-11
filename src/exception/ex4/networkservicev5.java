package exception.ex4;


public class networkservicev4 {
    public void sendmessage(String data){
        String address = "http://example.com";
        networkclientv4 client = new networkclientv4(address);
        client.initerror(data);//추가

        try {
            client.connect();
            client.send(data);
        } finally{
            client.disconnect();
        }

    }
}
