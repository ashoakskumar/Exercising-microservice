package com.ashok.innerclass;

interface Anonymous{
	public void m1();
}

public class AnonymousInnerClass {

	public static void main(String[] args) {
		Anonymous anonymous = new Anonymous() {
			
			@Override
			public void m1() {
				System.out.println("This is Anonymous Inner class");
				
			}
		};
		anonymous.m1();
	}
	
}
