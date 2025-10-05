package comparable;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ComparableMainClas3s {

	public static void main(String[] args) {

		List<Student> students = Arrays.asList(
				new Student(3, "Prabhakar", "Mumbai"),
				new Student(1, "Rohit", "Patna"),
				new Student(2, "Amit", "Delhi"),
				new Student(4, "Sneha", "Bengluru"),
				new Student(5, "Adam", "Mumbai"),
				new Student(6, "Jhon", "Chennai"));
		
		System.out.println("Before Sort :- " + students);
		Collections.sort(students);
		System.out.println("Students :- " + students);
	}
}
