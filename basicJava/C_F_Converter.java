package basicJava;

public class C_F_Converter {
    public static void main(String[]args){
        double C = 23.2;

        double F = 32 + (9/5) * C;
        C = ((F-32)*5) /9;

        System.out.println(F);
        System.out.println(C);

    }
}
