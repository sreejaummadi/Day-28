package com.codegnan.oop.overriding;

import java.util.Objects;

public class Student {
	String name;
	int age;
	public Student(String name, int age) {
		super();
		this.name = name;
		this.age = age;
	}
	
	@Override
	public String toString() {
		return "Student [name=" + name + ", age=" + age + "]";
	}
	

	@Override
	public int hashCode() {
		return Objects.hash(age, name);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Student other = (Student) obj;
		return age == other.age && Objects.equals(name, other.name);
	}

	public static void main(String[] args) {
		//toString
		Student student=new Student("Sree",20);
		System.out.println(student.toString());
		//.equals
		Student s1=new Student("Sree",20);
		Student s2=new Student("Sreeja",21);
		Student s3=new Student("Sree",20);
		Student s4=s2;
		System.out.println(s1.equals(s2));
		System.out.println(s1.equals(s3));
		System.out.println(s2.equals(s4));
	}

}
