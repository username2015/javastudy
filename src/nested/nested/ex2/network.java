package nested.nested.ex2;


public class network {
    public void sendmessage(String text){
        networkmessage networkmessage = new networkmessage(text);
        networkmessage.print();
    }

    private static class networkmessage {
        private String content;

        public networkmessage(String content) {
            this.content = content;
        }

        public void print(){
            System.out.println(content);
        }
    }

}
