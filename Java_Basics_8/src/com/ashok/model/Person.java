package com.ashok.model;

import java.util.Objects;

public class Person {

	private String name;
	private int age;
	private String place;
	private float salary;
	
	public Person() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Person(String name, int age, String place, float salary) {
		super();
		this.name = name;
		this.age = age;
		this.place = place;
		this.salary = salary;
	}
	public String getName() {
		return this.getName();
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getPlace() {
		return place;
	}
	public void setPlace(String place) {
		this.place = place;
	}
	public float getSalary() {
		return salary;
	}
	public void setSalary(float salary) {
		this.salary = salary;
	}
	
	@Override
	public int hashCode() {
		return Objects.hash(age, name, place, salary);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Person other = (Person) obj;
		return age == other.age && Objects.equals(name, other.name) && Objects.equals(place, other.place)
				&& Float.floatToIntBits(salary) == Float.floatToIntBits(other.salary);
	}
	@Override
	public String toString() {
		return "Person [name=" + name + ", age=" + age + ", place=" + place + ", salary=" + salary + "]";
	}
	
}
