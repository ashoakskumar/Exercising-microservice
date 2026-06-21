package com.ashok.abstracts;

interface payable{
	public void paid();
}
abstract class Payment implements payable{
	
	public abstract void pay();
	public  void paid() {
		System.out.println("paid12");
	}
	
}

public class AbstractEx extends Payment{
	
	final int x;
	{
		x = 10;
	}
	
//	AbstractEx(){
//			x=10;
//	}
	@Override
	public void pay() {
		int uu = 00;
		// TODO Auto-generated method stub
		
	}
	public  void paid() {
		System.out.println("paid2");
	}
	protected void ppay() {
		System.out.println("protected");
	}
	public static void main(String[] args) {
		Payment payment = new AbstractEx();
		payment.paid();
		String ss = new String("string");
		ss.concat("new");
		System.out.println(ss);
	}
	
}
