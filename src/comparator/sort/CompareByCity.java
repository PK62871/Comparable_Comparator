package comparator.sort;

import java.util.Comparator;

import comparator.Student;

public class CompareByCity implements Comparator<Student> {

	@Override
	public int compare(Student s1, Student s2) {
		return s1.getCity().compareTo(s2.getCity());
	}

}
