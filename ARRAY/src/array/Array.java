package array;

public class Array {
	public static void main(String[]args) {
	int[] marks= {10,20,30,45,55};
	System.out.println("first marks:"+marks[4]);
	System.out.println("second marks:"+marks[3]);
	System.out.println("third marks:"+marks[2]);
	System.out.println("fourth marks:"+marks[1]);
	System.out.println("last marks:"+marks[0]);
	for(int i=0;i<marks.length;i++) {
		System.out.println(marks[i]);
	}
}
}
