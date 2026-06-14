package ComparatorExample;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ComparatorEx {

	public static void main(String[] args) {
		List<Student> list = new ArrayList();

		Student s1 = new Student(83, 69, 45, 80);
		list.add(s1);
		Student s2 = new Student(40, 59, 95, 77);
		list.add(s2);
		Student s3 = new Student(88, 59, 85, 60);
		list.add(s3);
		Student s4 = new Student(96, 99, 79, 90);
		list.add(s4);
		Student s5 = new Student(89, 88, 95, 86);
		list.add(s5);

		Collections.sort(list, new Abcd());
		// Collections.reverse(list);

		for (Student s : list) {
			System.out.println(s);
		}
	}
}