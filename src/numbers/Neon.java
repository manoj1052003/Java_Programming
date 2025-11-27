package numbers;

public class Neon {
	static int sum(int n) {
		int s=0;
		while(n>0) {
			int r= n%10;
			s=r+s;
			n=n/10;
		}
		return s;
	}
	
	public static void main(String[] args) {
		int t= 11;
		int n=1;
		n=t*t;
		if(sum(n)==t) {
			System.out.println("Neon");
		}
		else {
			System.out.println("Not_Neon");
		}
	}

}

