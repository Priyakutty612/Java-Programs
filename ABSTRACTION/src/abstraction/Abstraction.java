package abstraction;
abstract class A{
	abstract void display();
}
class B extends A{
	void display() {
		System.out.println("Hello Priyadharshini Rajmohan");
	}
}
public class Abstraction {
	public static void main(String[]args) {
		A obj=new B();
		obj.display();
	}

}
