package arrays;

public class Sort {
	public static int issortedasc(int a[]) {
		for(int i=0;i<a.length-1;i++) {
			if(a[i]>a[i+1]) {
				return 0;
			}
		}
		return 1;
		
	}
	public static int issorteddec(int a[]) {
		for(int i=0;i<a.length-1;i++) {
			if(a[i]<a[i+1]) {
				return 0;
			}
		}
		return 1;
		
	}

	public static void main(String[] args) {
		int a[]= {90,80,60,40,20};
		int res = issorteddec(a);
		int res2= issortedasc(a);
		if (res==1) {
			System.out.println("Descending Sorted");
		}
		else if(res2==1) {
			System.out.println("Ascending Sorted");
		}
		else {
			System.out.println("Unsorted");
		}

	}

}
