package com.ashok.varargs;

import java.util.Scanner;
interface StudentImpl{
	public void run();
}
class Student implements StudentImpl{
	private int age;
	private String name;
	public void setAge(int age) {
		this.age = age;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return this.age;
	}
	public String getName() {
		return this.name;
	}
	public void run() {
		System.out.println("run");
	}
}

public class VarArgsExercise {
	
	static void sum(int... x) {
		int total = 0;
		for(int x1:x) {
			total += x1;
		}
		System.out.println("total:"+ total);
	}
	static void sum(int[][]... x) {
		for(int x1[][] : x) {
			for(int x2[] : x1) {
				for(int x3 : x2) {
				System.out.println("3d: "+ x3);
				}
			}
		}
	}
	public static void main(String... args) {
//		sum(1,2,3);
//		sum(4,5,6,7,8);
//		sum(new int[][][]{{{1,2,3},{4,5,6},{4,5,6}},{{7,8,9},{10,11,12},{13,14,15}}});
//		Scanner sc =new Scanner(System.in);
//		System.out.println("Enter 1st value: \n");
//		int val1 = sc.nextInt();
//		System.out.println("Enter 2nd value: \n");
//		int val2 = sc.nextInt();
//		System.out.println("Enter 3rd value: \n");
//		int val3 = sc.nextInt();
//		sc.close();
//		System.out.println(val1 +","+val2+","+val3);
//		byte x = 64;
//		byte x1 = 65;
//		byte x2 =  (byte) (x+x1);
//		System.out.println(x + 3.0001);
//		System.out.println(++x);
//		Student s1 = new Student();
//		s1.setAge(10);
//		s1.setName("Ashok");
//		Student s2 = new Student();
//		s2.setAge(10);
//		s2.setName("Ashok");
//		System.out.println(s1 instanceof Student);
//		System.out.println(s1 instanceof StudentImpl);
//		System.out.println(s1 instanceof Object);
//		String s = new String("Ashok");
//		String ss = "Ashok";
//		System.out.println(s instanceof Object);
//		System.out.println(true ^ true);
//		System.out.println(false ^ true);
//		System.out.println(false ^ false);
//		System.out.println(4 & 5);
//		System.out.println(4 | 5);
//		System.out.println( 4 ^ 5);
		int a,b,c;
		a=b=c=10;
		final int w =1;
		System.out.println("a:"+a+","+c+","+b);
		switch(w) {
		case 0: {
			System.out.println("case1");
			
		}
		case 1: {
			System.out.println("case2");
		}
		case 2: 
			System.out.println("case 5");
			System.out.println("case 5");
			System.out.println("case 5");
			System.out.println("case 5");
		default:{
			System.out.println("default");
		}
		}
		int fori = 0;
		for(System.out.println(fori);fori<10;fori++) {
			if(fori == 4)
				continue;
			System.out.println(fori);
		}
		int block = 10;
		block1:{
			System.out.println("block b1");
			if(block ==10)
				break block1;
			System.out.println("end");
		}
	}
}
