package Patterns;

public class NumRev {
	public static void main(String[] args) {
		int row=5;
		int k=0;
		int n=0;
		for(int i=1;i<=row;i++) {
			n+=i;
			k=n;
			for(int j=1;j<=i;j++) {
				System.out.print(k +" ");
				k--;
			}
			System.out.println();
		}
	}

}
