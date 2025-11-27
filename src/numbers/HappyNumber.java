package numbers;

public class HappyNumber {
	static int find (int n) {
		int res=0;
		while(n>0) {
			int r=n%10;
			res=r*r+res;
			n=n/10;
		}
		return res;
	}
	public static void main(String[] args) {;
		for (int i = 1; i <= 100; i++) {
			int n = i;
			int res = find(n);
			while(res != 4 && res != 1) {
				res = find(res);
			}
			if (res == 1) {
				System.out.print(i + " ");
			}
		}
	}
}