package exception.ex1;


public class networkservicev1_2 {
    public void sendmessage(String data){
        String address = "http://example.com";
        networkclientv1 client = new networkclientv1(address);
        client.initerror(data);//추가

        String connectresult = client.connect();
        //결과가 성공이 아니다 -> 오류다.
        if(isError(connectresult)){
            System.out.println("[네트워크 오류 발생] 오류 코드: " +connectresult);
            return;
        }


        String sendresult = client.send(data);
        if(isError(sendresult)){
            System.out.println("[네트워크 오류 발생] 오류 코드: " +sendresult);
            return;
        }

        client.disconnect();
    }

    private static boolean isError(String connectresult) {
        return !connectresult.equals("success");
    }

    private static String getString(String connectresult) {
        return getConnectresult(connectresult);
    }

    private static String getConnectresult(String connectresult) {
        return connectresult;
    }
}
