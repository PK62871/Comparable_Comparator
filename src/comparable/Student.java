package comparable;

public class Student implements Comparable<Student> {

	private int id;
	private String name;
	private String city;

	Student(int id, String name, String city) {
		this.id = id;
		this.city = city;
		this.name = name;

	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	// 1st way to do
//	@Override
//	public int compareTo(Student student) {
//	    return Integer.compare(this.id, student.id);
//	}

	// 2nd way to do
	// @Override
//	public int compareTo(Student student) {
//	    if (this.id > student.id) {
//	        return 1;   // this.id is greater than student.id → this object is "larger" → goes after in sorting
//	    } else if (this.id < student.id) {
//	        return -1;  // this.id is smaller than student.id → this object is "smaller" → goes before in sorting
//	    } else {
//	        return 0;   // this.id equals student.id → considered equal → order stays the same
//	    }
//	}

	// If we want to sort by any String Value...................
	@Override
	public int compareTo(Student student) {
		return this.name.compareTo(student.name);
	}

	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", city=" + city + "]";
	}

}
