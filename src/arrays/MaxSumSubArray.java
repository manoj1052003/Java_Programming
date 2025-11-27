package arrays;

public class MaxSumSubArray {
	public static void main(String[] args) {
		int a[]= {5,10,20,15,5,10,30};
		int size=3;
		int maxsum=0;
		for(int i=0;i<=a.length-size;i++) {
			int sub_array_sum=0;
			for(int j=i;j<i+size;j++) {
				sub_array_sum+=a[j];
			}
			if(sub_array_sum>maxsum) {
				maxsum=sub_array_sum;
				
			}
			
		}
		System.out.println(maxsum);
		
	}
	

}
