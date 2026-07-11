package exception.ex4;

import exception.ex4.exception.connectexxceptionv4;
import exception.ex4.exception.networkclientexceptionv4;
import exception.ex4.exception.sendexcptionv4;

public class networkclientv4 {
    private final String address;
    public boolean connecterror;
    public boolean senderror;

    public networkclientv4(String address) {
        this.address = address;
    }

    public String connect()  {
        if(connecterror){
            throw  new connectexxceptionv4(address,address + " 서버 연결 실패");
        }
        //연결 성공
        System.out.println(address + " 서버 연결 성공");
        return "success";
    }
    public String send(String data)  {
        if(senderror) {
            throw new sendexcptionv4(data, address + " 서버에 데이터 전송 실패 : " + data);
            //throw  new RuntimeException("ex");
        }
        //전송 성공
            System.out.println(address + " 서버에 데이터 전송: " + data);
            return "success";
    }
    public void disconnect(){
        System.out.println(address + " 서버 연결 해제");
    }
    public void initerror(String data){
        if(data.contains("error1")){
            connecterror = true;
        }
        if(data.contains("error2")){
            senderror = true;
        }
    }
}
