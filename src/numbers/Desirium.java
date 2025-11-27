package numbers;

public class Desirium {
	static int power(int base,int pow) {
		int res = 1;
		while(pow > 0) {
			res=res*base;
			pow--;
		}
		return res;
		
	}
	static int count(int n) {
		int count=0;
		while(n>0) {
			n=n/10;
			count++;
		}
		return count;
	}
	static int desi(int n) {
		int no_of_digits = count(n);
		int res=0;
		while(n>0) {
			int rem =n % 10;
			res = power(rem,no_of_digits)+res;
			n=n/10;
			no_of_digits--;
			
		}
		return res;
	}
	
	
	public static void main(String[] args) {
		int n= 89;
		int res=desi(n);
		if(res==n) {
			System.out.println("Desirium");
		}
		else {
			System.out.println("Not_Desirium");
		}
	}
}
