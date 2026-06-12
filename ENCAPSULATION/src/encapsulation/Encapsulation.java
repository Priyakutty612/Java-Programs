package encapsulation;
class info{
	public void setAge(int a) {
		age=a;
	}
	private int age;
	public int getAge() {
		return age;
	}
}
public class Encapsulation {
	public static void main(String[]args) {
		info obj=new info();
			obj.setAge(2200);
			System.out.println(obj.getAge());
	}

}
