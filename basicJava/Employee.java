package basicJava;
public class Employee {
    String name;
    int id;
    int mob;
    float salary;
    String depart;

    public static void main(String[]args){
        Employee emp1 = new Employee();
        Employee emp2 = new Employee();
        Employee emp3 = new Employee();
        Employee emp4 = new Employee();
        Employee emp5 = new Employee();

        emp1.name = "Gomu";
        emp1.id = 101;
        emp1.mob = 12345;
        emp1.salary = 50000;
        emp1.depart = "IT";

        emp2.name = "Somu";
        emp2.id = 102;
        emp2.mob = 12346;
        emp2.salary = 60000;
        emp2.depart = "IT HelpDesk";

        emp3.name = "Tomu";
        emp3.id = 103;
        emp3.mob = 12347;
        emp3.salary = 70000;
        emp3.depart = "IT Software";
        
        emp4.name = "Chomu";
        emp4.id = 104;
        emp4.mob = 12348;
        emp4.salary = 80000;
        emp4.depart = "IT Developer";

        emp5.name = "Domu";
        emp5.id = 105;
        emp5.mob = 12349;
        emp5.salary = 100000;
        emp5.depart = "IT Manager";

        System.out.println(emp1.name + "  "+emp1.id+ "  "+emp1.mob + "  "+emp1.salary + "  "+emp1.depart);
        System.out.println(emp2.name + "  "+emp2.id+ "  "+emp2.mob + "  "+emp2.salary + "  "+emp2.depart);    
        System.out.println(emp3.name + "  "+emp3.id+ "  "+emp3.mob + "  "+emp3.salary + "  "+emp3.depart);
        System.out.println(emp4.name + "  "+emp4.id+ "  "+emp4.mob + "  "+emp4.salary + "  "+emp3.depart);
        System.out.println(emp5.name + "  "+emp5.id+ "  "+emp5.mob + "  "+emp5.salary + "  "+emp5.depart);
    }
}
