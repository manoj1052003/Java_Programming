package arrays;
public class FindNumPresent {
	static int lsearch(int a[],int b) {
		for(int i=0;i<a.length;i++) {
			
			System.out.println("LIN");
			if(a[i]==b) {
				return i;
			}	
		}
		return -1;
	}
	static int b_search(int a[],int b) {
		int f=0;
		int l = a.length-1;
		int mid = 0;
		
		while(f<=l) {
			
			System.out.println("BIN");
			
			mid=(f+l)/2;
			if(a[mid]==b) {
				return mid;
			}
			else if(b>a[mid]) {
				f=mid+1;
			}
			else {
				l=mid-1;
			}
		}
		return -1;
				
	}
	public static void main(String[] args) {
		int a[]= {1,2,3,4,5,6,7};
		int b=1;
		int res = lsearch(a,b);
		int res2 = b_search(a,b);
		System.out.println(res>=0 ? "Found at "+res : "Not Found");
		System.out.println(res2>=0 ? "Found at "+res2 : "Not Found");
	
	}

}
