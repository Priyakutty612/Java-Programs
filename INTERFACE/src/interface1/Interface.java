package interface1;

interface A{
	void run();
}
class B implements A{
	public void run() {
		System.out.println("Hello Kutty");
	}
}
public class Interface {
	public static void main(String[]args) {
		A obj=new B();
		obj.run();
	}

}

