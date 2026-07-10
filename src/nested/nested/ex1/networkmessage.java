package nested.nested.ex1;

public class networkmessage {
    private String content;

    public networkmessage(String content) {
        this.content = content;
    }

    public void print(){
        System.out.println(content);
    }
}
