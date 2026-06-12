package encapsulation;
class stud{
	public void setMark(float a) {
		Mark=a;
	}
	private float Mark;
	public float getMark() {
		return Mark;
	}
}

public class Encapsule {
	public static void main(String[]args) {
		stud abc=new stud();
		abc.setMark(800);
		System.out.println(abc.getMark());
	}

}
