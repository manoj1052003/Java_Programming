package numbers;

public class Spy {
	static int sum(int n) {
		int s=0;
		while(n>0) {
			int r= n%10;
			s=r+s;
			n=n/10;
		}
		return s;
	}
	static int prod(int n) {
		int p=1;
		while(n>0) {
			int r= n%10;
			p=r*p;
			n=n/10;
		}
		return p;
	}
	public static void main(String[] args) {
		int n= 420;
		if(sum(n)==prod(n)) {
			System.out.println("Spy");
		}
		else {
			System.out.println("Not_Spy");
		}
	}

}
