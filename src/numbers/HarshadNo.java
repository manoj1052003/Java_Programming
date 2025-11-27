package numbers;

public class HarshadNo {
	static int harsh(int n) {
		int s=0;
		while(n>0) {
			int r= n%10;
			s=r+s;
			n=n/10;
		}
		return s;
	}
	public static void main(String[] args) {
		int n= 18;
		if(n%harsh(n)==0) {
			System.out.println("Harshad");
		}
		else {
			System.out.println("Not_Harshad");
		}
	}

}
