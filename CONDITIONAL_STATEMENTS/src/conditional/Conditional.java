package conditional;

public class Conditional {
	public static void main(String[]args) {
	int marks=80;
	if(marks>=90) {
		System.out.println("A grade");
	}else if(marks>=80){
		System.out.println("B grade");
	}else if(marks>=60){
		System.out.println("C grade");
	}else if(marks>=50){
		System.out.println("D grade");
	}else {
		System.out.println("Fail");
	}
}
}