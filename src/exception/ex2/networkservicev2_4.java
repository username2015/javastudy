package exception.ex2;

public class networkservicev2_3 {
    public void sendmessage(String data){
        String address = "http://example.com";
        networkclientv2 client = new networkclientv2(address);
        client.initerror(data);//추가

        try {
            client.connect();
            client.send(data);
            client.disconnect();
        } catch (networkclientexceptionv2 e) {
            System.out.println("[오류] 코드: " + e.getErrorcode() + "메시지: " + e.getMessage());
        }
    }
}
