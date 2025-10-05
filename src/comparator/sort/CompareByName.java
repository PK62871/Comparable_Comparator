package comparator.sort;

import java.util.Comparator;

import comparator.Student;

public class CompareByName implements Comparator<Student> {

	@Override
	public int compare(Student s1, Student s2) {
		
		return s1.getName().compareTo(s2.getName());
	}

}
