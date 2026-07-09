package enumeration.test;

public class authgrademain1 {
    public static void main(String[] args) {
        Authgrade[] values = Authgrade.values();
        for (Authgrade value : values) {
            System.out.println("grade = " + value.name()+ ", level=" + value.getLevel()+", " +
                    "설명=" + value.getDescription());
        }
    }
}
