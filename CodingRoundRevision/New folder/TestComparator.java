import java.lang.*;
import java.util.*;

class Student implements Comparator<Student>{
	private int id;
	private String name;
	
	public Student(){}
	
	public Student(int id, String name){
		this.name = name;
		this.id = id;
	}
	
	public String toString(){
		return id+" - "+name;
	}
	
	public int compare(Student s1, Student s2){
		return s1.name.compareTo(s2.name);
	}
}

class TestComparator{
	public static void main(String args[]){
		List<Student> stdList = new ArrayList<>();
		stdList.add(new Student(4, "Kavita"));
		stdList.add(new Student(1, "Sunita"));
		stdList.add(new Student(3, "Flower"));
		stdList.add(new Student(2, "Akshay"));
		Collections.sort(stdList, new Student());
		System.out.println(stdList);
		
	}
}