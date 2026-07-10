package nested.nested.ex1;

public class network {
    public void sendmessage(String text){
        networkmessage networkmessage = new networkmessage(text);
        networkmessage.print();
    }
}
