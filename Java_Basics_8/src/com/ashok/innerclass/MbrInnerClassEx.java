package com.ashok.innerclass;

public class MbrInnerClassEx {

	 protected class InCls{
		public InCls(){
			System.out.println("Inner class");
		}
		public void m1() {
			System.out.println("This is inner class method");
		}
	}
	public static void main(String[] args) {
		MbrInnerClassEx mbr = new MbrInnerClassEx();
		MbrInnerClassEx.InCls inCls = mbr.new InCls();
		inCls.m1();
	}
}
