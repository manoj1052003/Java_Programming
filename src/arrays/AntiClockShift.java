package arrays;

import java.util.Arrays;

public class AntiClockShift {

	public static void main(String[] args) {
		int a[] = {20,10,15,30,45,60};
		int temp=a[0];
		for(int i=1;i<a.length;i++) {
			a[i-1]=a[i];
			
		}
		a[a.length-1]=temp;
		System.out.println(Arrays.toString(a));
	}

}
