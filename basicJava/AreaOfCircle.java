package basicJava;

public class AreaOfCircle {
    public static void main(String[] args){
        double pi = 3.14;
        float r = 5.5f;

        double area = pi * (r*r);
        System.out.print("Area of Circle=");
        System.out.println(area);

        double pc = 2*pi*r;
        System.out.print("Perimeter of Circle=");
        System.out.println(pc);
    }
}
