package exception.ex3;


import exception.ex3.exception.connectexxceptionv3;
import exception.ex3.exception.networkclientexceptionv3;
import exception.ex3.exception.sendexcptionv3;

public class networkservicev3_2 {
    public void sendmessage(String data){
        String address = "http://example.com";
        networkclientv3 client = new networkclientv3(address);
        client.initerror(data);//추가

        try {
            client.connect();
            client.send(data);
        } catch (connectexxceptionv3 e) {
            System.out.println("[연결 오류] 주소: " + e.getAddress() + ", 메시지: " + e.getMessage());
        } catch (networkclientexceptionv3 e) {
            System.out.println("[네트워크 오류] 메시지: " + e.getMessage());
        } catch (Exception e ){
            System.out.println("[알 수 없는 오류] 메시지: " + e.getMessage());
        } finally{
            client.disconnect();
        }

    }
}
