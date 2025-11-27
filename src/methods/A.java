package methods;

public class A {
	static void print_Num(int num) {
		if(num==0) {
			return;
		}
		print_Num(num-1);
		System.out.println(num);
		
		
	}
	public static void main(String[] args) {
		int n=4;
		print_Num(n);
	}

}
