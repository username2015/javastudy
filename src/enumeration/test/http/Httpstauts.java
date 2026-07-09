package enumeration.test.http;

public enum Httpstauts {
    ok(200,"ok"),
    BAD_REQUST(400,"Bad Requset"),
    NOT_FOUND(404,"Not Found"),
    INTERNAL_SERVER_ERROR(500,"Internal Server Error");
    private  int code;
    private  String message;

    Httpstauts(int code, String message) {
        this.code = code;
        this.message = message;
    }

    public int getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }

    public static Httpstauts findByCode(int code) {
        Httpstauts[] values = values();
        for (Httpstauts status : values) {
            if(status.getCode() == code){
                return status;
            }
        }
        return null;
    }

    public boolean issuccess(){
        return code >=200 && code <=299;
    }
}
