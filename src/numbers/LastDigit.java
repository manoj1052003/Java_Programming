package numbers;

public class LastDigit {
	static int reverse (int n) {
		int res=0;
		while(n>0) {
			int ld =n%10;
			res = res*10+ld;
			n=n/10;
		
		}
		return res;
	}
	public static void main(String[] args) {
		int n=121;
		int res=reverse(n);
		if(n==res) {
			System.out.println("Palindrome");
		}
		else {
			System.out.println("Not a Palindrome");
		}
	}

}
