package basicJava;

public class InstanceOfOprator {
    public static void main(String[] args) {
        InstanceOfOprator i = new InstanceOfOprator();
        if (i instanceof InstanceOfOprator) {
            System.out.println(1);
        }
    }
}