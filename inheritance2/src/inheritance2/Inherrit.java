package inheritance2;
class Animal{
	void sound() {
		System.out.println("Animal singing");
		}
}
class dog extends Animal{
	void sound() {
		System.out.println("dog barks");
	}
}
class cat extends Animal{
	void sound() {
		System.out.println("cat meows");
	}
}
public class Inherrit {
public static void main(String[]args) {
	Animal a;
	a=new Animal();
	a.sound();
	a=new dog();
	a.sound();
	a=new cat();
	a.sound();
	
}
}
