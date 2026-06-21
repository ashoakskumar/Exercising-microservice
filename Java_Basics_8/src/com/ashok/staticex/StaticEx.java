package com.ashok.staticex;

public class StaticEx {

	static int x = 10;
	int xx = 9;
	static void m1() {
		StaticEx ex = new StaticEx();
		System.out.println("this is static method"+ ex.xx);
	}
	void m2() {
		int y = x;
		System.out.println(y);
		this.x = xx;
	}
	static class rules{
		static void rule() {
			System.out.println("rules");
		}
	}
	public static void main(String[] args) {
		System.out.println(StaticEx.x);// static variable
		StaticEx.m1(); // static method
		StaticEx.rules rules = new StaticEx.rules(); // static inner class
		rules.rule();
		StaticEx.rules.rule();// static inner class
	}
}
