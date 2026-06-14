package basicJava;
public class MathMethod {
    public static void main(String[]args){
        int num1 = 5;
        int num2 = 6;

        int sqRoot = (int)Math.sqrt(num1);
        System.out.println(sqRoot);

        int min = (int)Math.min(num1,num2);
        System.out.println(min);

        int max = (int)Math.max(num1,num2);
        System.out.println(max);

        int power = (int)Math.pow(num1,num2);
        System.out.println(power);

        double loga = Math.log(num1);
        System.out.println(loga);

    }
}
