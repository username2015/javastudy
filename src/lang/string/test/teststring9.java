package lang.string.test;

public class teststring9 {
    public static void main(String[] args) {
        String email = "hello@example.com";

        String[] parts = email.split("@");
        String idpart = parts[0];
        String domainpart = parts[1];
        System.out.println("id: " + idpart);
        System.out.println("domain: " + domainpart);
    }
}
