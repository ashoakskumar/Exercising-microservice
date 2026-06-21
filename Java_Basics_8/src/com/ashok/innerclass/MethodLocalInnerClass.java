package com.ashok.innerclass;

public class MethodLocalInnerClass {

	public void m1() {
		class InnerClass{
			public InnerClass() {
				System.out.println("Inside method Inner class");
			}
			public void innerM1() {
				System.out.println("Inside M1 Inner class");
			}
		}
		InnerClass cls = new InnerClass();
		cls.innerM1();
	}
	public static void main(String[] args) {
		MethodLocalInnerClass inner = new MethodLocalInnerClass();
		inner.m1();
	}
}
