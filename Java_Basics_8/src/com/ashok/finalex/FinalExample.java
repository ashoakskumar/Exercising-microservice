package com.ashok.finalex;

final class nonextend{
	private int x =0;
	
}
class superclass {
	final void m1() {
		System.out.println("superclass");
	}
}
public class FinalExample extends superclass{

	final int i;
	FinalExample(){
		i=10;
	}
	 void m12() {
		System.out.println("superclass");
	}
}
