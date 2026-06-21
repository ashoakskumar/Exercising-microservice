package com.ashok.innerclass;

public class StaticNestedClass {

	static class NestedClass{
		public  void m2() {
			System.out.println("This is static nested class00");
		}
		public static void m1() {
			System.out.println("This is static nested class00");
		}
	}
	public static void main(String[] args) {
		StaticNestedClass.NestedClass nested = new NestedClass();
		nested.m2();
		StaticNestedClass.NestedClass.m1();
	}
}
