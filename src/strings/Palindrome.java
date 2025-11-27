package strings;

public class Palindrome {
	public static void main(String[] args) {
		String s="MadaM";
		String res="";
		for(int i=0;i<s.length();i++) {
			res=s.charAt(i)+res;	
		}
		System.out.println(res);
		if(s.equals(res)) {
			System.out.println("palindrome");
		}
		else {
			System.out.println("not palindrome");
		}
		
	}

}
