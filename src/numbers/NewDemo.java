package numbers;

public class NewDemo {
	
	public static void main(String[] args) {
		int a = 22,b= 48;
		int great=(a>b)?a:b;
		int lcm=1;
		for(int i=great;i <=a*b;i++) {
			if(i%a==0 && i%b==0) {
				System.out.println(i);
				lcm=i;
				break;
				
			}
		}
		System.out.println("LCM=" + lcm);
}
}
