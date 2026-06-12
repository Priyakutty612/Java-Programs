package sample1;

public class Sample1 {
	int add(int a, int b) {
		return a+b;
	}
	int add(int a, int b, int c) {
		return a+b+c;
	}
	double add(double a,double b) {
		return a+b;
	}


public static void main(String[]args) {
	Sample1 abc=new Sample1();
	System.out.println(abc.add(20, 30));
	System.out.println(abc.add(20, 10, 1000));
	System.out.println(abc.add(20, 40));
}
}