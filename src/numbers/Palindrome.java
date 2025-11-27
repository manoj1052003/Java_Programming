package numbers;

public class Palindrome {
	static int reverse (int i) {
		int res=0;
		while(i>0) {
			int ld =i%10;
			res = res*10+ld;
			i=i/10;
		
		}
		return res;
	}
	public static void main(String[] args) {
		for(int i=1;i<=1000;i++) {
			int res=reverse(1);
			if(i==res) {
			System.out.println(i);
		}
		}
	}

}
