package lang.object.equals;

public class equalsmainv2 {
    public static void main(String[] args) {
        userv2 user1 = new userv2("id-100");
        userv2 user2 = new userv2("id-100");

        System.out.println("identity = " + (user1 == user2));
        System.out.println("equlity = " + user1.equals(user2));
    }
}
