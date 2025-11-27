 package strings;

public class PerfectParanthesis {

	public static void main(String[] args) {
		String s = "{([])}";
		char a[]=new char[s.length()];
		int p=-1;
		for(int i=0;i<s.length();i++) {
			char c = s.charAt(i); 
			if(c=='{'||c=='('||c=='[') {
				p++;
				a[p]=c;
			}
			if(c==')'&&a[p]=='(') {
				p--;
			}
			if(c=='}'&&a[p]=='{') {
				p--;
			}
			if(c==']'&&a[p]=='[') {
				p--;
			}
		}
		if(p==-1) {
			System.out.println("Balanced");
		}
		else {
			System.out.println("Not-Balanced");
		}
		
				
	}

}
