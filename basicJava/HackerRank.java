package basicJava;
public class HackerRank {
    public static void main(String[]args){

        System.out.println("================================");
        String str = "java";
        int l = str.length();
        int i = 100;
        if (l<=15 && i<=999 ) {
            System.out.println(str +"   "+ i);
        }
        str = "cpp";
        l = str.length();
        i = 65;
        if (l<=15 && i<=1000 ) {
            System.out.println(str +"   "+ i);
        }
        str = "python";
        l = str.length();
        i = 50;
        if (l<=15 && i<=1000 ) {
            System.out.println(str +"   "+ i);
        }
        System.out.println("================================");
    }
}
