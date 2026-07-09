package enumeration.test;

public enum Authgrade {
    guest(1,"손님"),
    login(2,"로그인 회원"),
    admin(3,"관리자");

    private  final int level;
    private  final  String description;

    Authgrade(int level, String description) {
        this.level = level;
        this.description = description;
    }

    public int getLevel() {
        return level;
    }

    public String getDescription() {
        return description;
    }
}
