package arrays;

public class MaxVal {

	public static void main(String[] args) {
		int a[]= {-60,-70,-40,-50,-90,-20};
		int res=a[0];
		for(int i=0;i<a.length;i++) {
			if(res<a[i]) {
				res = a[i];
			}
		}
		System.out.println( "Maximum value is "+res);

	}

}
