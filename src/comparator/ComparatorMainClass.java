package comparator;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import comparator.Student;
import comparator.sort.CompareByCity;
import comparator.sort.CompareById;
import comparator.sort.CompareByName;

public class ComparatorMainClass {

	public static void main(String[] args) {
		
		List<Student> students = Arrays.asList(
				new Student(3, "Prabhakar", "Mumbai"),
				new Student(1, "Rohit", "Patna"),
				new Student(2, "Amit", "Delhi"),
				new Student(4, "Sneha", "Bengluru"),
				new Student(5, "Adam", "Mumbai"),
				new Student(6, "Jhon", "Chennai"));
		
		System.out.println("Before Sorting :- " + students);
		
		//Sort By Id:--
		//Collections.sort(students,Comparator.comparingInt(Student::getId));
		
		//call Sorting implemnted Method:-
		Collections.sort(students,new CompareById());
		System.out.println("After Sort By ID :- " + students);
		
		//sort By Name :----------
		//Collections.sort(students,Comparator.comparing(Student::getName));
		
		//Call Sorting implemented Method :---
		Collections.sort(students,new CompareByName());
		System.out.println("After Sort By Name :- " + students);
		
		//sort By City"---------
		//Collections.sort(students,Comparator.comparing(Student::getCity));
		
		//Call Sorting implemented Method :---
		Collections.sort(students,new CompareByCity());
		System.out.println("After Sort By City :- " + students);
	}
}
