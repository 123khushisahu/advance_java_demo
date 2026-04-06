package p1;

public abstract class BBB {
	abstract void meth1();
	public static void main(String[] args) {
		BBB obj=new BBB() {
			
			@Override
			void meth1() {
System.out.println("HE");				
			}
		};
		obj.meth1();
		
	}

}
