package exception.ex3;


import exception.ex3.exception.connectexxceptionv3;
import exception.ex3.exception.networkclientexceptionv3;
import exception.ex3.exception.sendexcptionv3;

public class networkservicev3_1 {
    public void sendmessage(String data){
        String address = "http://example.com";
        networkclientv3 client = new networkclientv3(address);
        client.initerror(data);//추가

        try {
            client.connect();
            client.send(data);
        } catch (connectexxceptionv3 e) {
            System.out.println("[연결 오류] 주소: " + e.getAddress() + ", 메시지: " + e.getMessage());
        } catch (sendexcptionv3 e) {
            System.out.println("[전송 오류] 전송 데이터: " + e.getSenddate() + ", 메시지: " + e.getMessage());
        } catch (networkclientexceptionv3 e) {
            throw new RuntimeException(e);
        } finally {
            client.disconnect();
        }

    }
}
