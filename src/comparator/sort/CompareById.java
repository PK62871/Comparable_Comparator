package comparator.sort;

import java.util.Comparator;

import comparator.Student;

public class CompareById implements Comparator<Student>{

	@Override
	public int compare(Student s1, Student s2) {
		return Integer.compare(s1.getId(),s2.getId());
	}

}
