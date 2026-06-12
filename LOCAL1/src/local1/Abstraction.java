package local1;
class student{
	private int mark;
	public void setMark(int a) {
		mark=a;
	}
	public double getMark() {
		return mark;
	}
}

public class Abstraction {

	public static void main(String[] args) {
		student c=new student();
		c.setMark(50);
		System.out.println(c.getMark());
		

	}

}
