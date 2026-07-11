package exception.ex3.exception;


public class networkclientv3 {
    private final String address;
    public boolean connecterror;
    public boolean senderror;

    public networkclientv3(String address) {
        this.address = address;
    }

    public String connect() throws networkclientexceptionv3 {
        if(connecterror){
            throw  new connectexxceptionv3(address,address + " 서버 연결 실패");
        }
        //연결 성공
        System.out.println(address + " 서버 연결 성공");
        return "success";
    }
    public String send(String data) throws sendexcptionv3 {
        if(senderror) {
            throw new sendexcptionv3(data, address + " 서버에 데이터 전송 실패 : " + data);
            //중간에 다른 예외가 발생했다고 가정
           // throw  new RuntimeException("ex");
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
