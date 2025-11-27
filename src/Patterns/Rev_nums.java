package Patterns;

public class Rev_nums {
	public static void main(String[] args) {
		int row=4;
		int sum=0;
		for(int i=1;i<=row;i++) {
			sum+=i;
		}
		int k=sum;
		for(int i=1;i<=row;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print(k +" ");
				k--;
		}
		System.out.println();
		
	}

	}
}
