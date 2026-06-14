//Palak Madam
package basicJava;

public class StaticVariable {
    String name;
    int id;
    float marks;
    static String schoolName;


    public static void main(String[]args){
        StaticVariable stu1 = new StaticVariable();
        StaticVariable stu2 = new StaticVariable();

        schoolName = "GDP";
        stu1.name = "Somu";
        stu1.id = 1;
        stu1.marks = 99.1f;

        stu2.name = "Gomu";
        stu2.id = 1;
        stu2.marks = 99.2f;
        System.out.println(stu1.name + "  "+stu1.id+ "  "+stu1.marks + "  "+schoolName);
        System.out.println(stu2.name + "  "+stu2.id+ "  "+stu2.marks + schoolName);
    }
}
