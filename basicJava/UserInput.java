package basicJava;

public class UserInput {
    // StartOfMainMethod
    public static void main(String[] args) {
        int x = 3;
        int y = 5;
        int result = 1; // Initialize result to 1
        for (int i = 0; i < y; i++) {
            result *= x; // Multiply result by x for y times
        }
        System.out.println(result);
    }
}