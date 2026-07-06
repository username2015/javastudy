package lang.object.equals;

public class equalsmainv1 {
    public static void main(String[] args) {
        userv1 user1 = new userv1("id-100");
        userv1 user2 = new userv1("id-100");
        System.out.println("identity = " + (user1 == user2));
        System.out.println("equality = " + (user1.equals(user2)));
    }
}
