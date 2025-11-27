package arrays;

import java.util.Arrays;

public class Reverse {

	public static void main(String[] args) {
		int a[]= {1,2,3,4,5};
		int first = 0;
		int last = a.length-1;
		while(first<last) {
			a[first]=a[first]+a[last];
			a[last]=a[first]-a[last];
			a[first]=a[first]-a[last];
			first++;
			last--;
		}
		System.out.println(Arrays.toString(a));

	}

}
