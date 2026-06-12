package local1;
abstract class fruit{
	abstract void taste();
}
class vegetables extends fruit{
	void taste() {
		System.out.println("Sweet");
	}
}

public class Abstractclass {

	public static void main(String[] args) {
		fruit a=new vegetables();
		a.taste();


	}

}
