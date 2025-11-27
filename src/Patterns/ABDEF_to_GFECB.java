package Patterns;

public class ABDEF_to_GFECB {
	public static void main(String[] args) {
		String s="ABDEF";
		String res="";
		for(int i=0;i<s.length();i++) {
			res=(char)(s.charAt(i)+1)+res;
			
		}
		System.out.println(res);
		
	}

}
