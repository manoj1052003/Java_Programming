package methods;

public class Reverse {
	static int reverse (int n, int res) {
		
		if(n==0) {
			return res;
		
		}
		return reverse(n/10, (res*10)+(n%10));
	}
	public static void main(String[] args) {
		int n=1234;
		int res=0;
		System.out.println(reverse(1234,0));
	}


}
