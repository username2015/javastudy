package lang.object.equals;

import java.util.Objects;

public class userv2 {
    private String id;

    public userv2(String id) {
        this.id = id;
    }

//    @Override
//    public  boolean equals(Object obj){
//        userv2 user= (userv2) obj;
//        return id.equals(user.id);
//        //string 은 ==은 아니라 .equals로 해야함
//    }


    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        userv2 userv2 = (userv2) o;
        return Objects.equals(id, userv2.id);
    }
}
