package inheritance;
class A{
	void start() {
	
	}
}
class B extends A{
	void start() {
	System.out.println("B is starting");
}
}

public class Inheritance {
	public static void main(String[]args) {
		A obj=new B();
		obj.start();
	}

}
