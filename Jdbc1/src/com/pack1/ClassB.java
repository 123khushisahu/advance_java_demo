package com.pack1;

interface InterfaceA{
	 void msg1();
	 void msg2();
	
}
 class ClassA{
	 public static InterfaceA display(String s1,String s2,String s3) {
		 System.out.println("display()called");
		return new InterfaceA() {
			@Override
			public void msg1() {
			System.out.println("java is awesome");	
			}
			
			@Override
			public void msg2() {
			System.out.println("hello world");	
			}
			
		};
	 }
	 
 }


public class ClassB {

	public static void main(String[] args) {
		
		InterfaceA iaobj = ClassA.display("url","uname","pwd");

								iaobj.msg1();					iaobj.msg2();
	}

}
