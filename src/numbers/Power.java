package numbers;

public class Power{
	static int power(int base,int pow) {
		int res = 1;
		while(pow > 0) {
			res=res*base;
			pow--;
		}
		return res;
		
	}
	public static void main(String[] args) {
		int res = power(4,3);
		System.out.print(res);
	}

}