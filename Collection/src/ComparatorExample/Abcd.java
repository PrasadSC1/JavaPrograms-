package ComparatorExample;

import java.util.Comparator;

public class Abcd implements Comparator<Student> {

	@Override
	public int compare(Student o1, Student o2) {
		{
			if (o1.ug > o2.ug)
				return 1;
			else if (o1.ug == o2.ug)
				return 0;
			else
				return -1;
		}
	}
}