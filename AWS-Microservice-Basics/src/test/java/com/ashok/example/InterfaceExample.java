package com.ashok.example;
interface Animal{
	abstract void behave();
	public static final String nam= "Animal" ;
}
class Dog implements Animal{
	public void behave() {
		System.out.println("Dog barks");
	}
}
class Cat implements Animal{
	public void behave() {
		System.out.println("Eat fish");
	}
}
public class InterfaceExample {
	
	public static void main(String[] args) {
		Animal dog = new Dog();
		Animal cat = new Cat();
		System.out.println(Animal.nam);
		dog.behave();
		cat.behave();
	}
}
