import java.lang.*;
import java.util.*;

class Student implements Comparable<Student>{
	private int id;
	private String name;
	
	public Student(int id, String name){
		this.id = id;
		this.name = name;
	}
	
	public int compareTo(Student other){
		return this.id - other.id;
	}
	
	public String toString(){
		return id+ " - "+name;
	}
}


class TestComparable{
	public static void main(String args[]){
		List<Student> stdList = new ArrayList<>();
		stdList.add(new Student(3, "Satish"));
		stdList.add(new Student(4, "Pooja"));
		stdList.add(new Student(1, "Tuhi"));
		stdList.add(new Student(2, "Sudeep"));
		Collections.sort(stdList);
		System.out.println(stdList);
	}
}

