package strings;

public class NoOfVovCons {
	public  static void main(String[] args) {
		String s="P$ent@agon123 Space";
		int vc=0;
		int cc=0;
		int sc=0;
		int nc=0;
		int splc=0;
		s=s.toLowerCase();
		for(int i=0;i<s.length();i++) {
			char c=s.charAt(i);	
			if ((c>=97&&c<=122)|| c==' '||(c>='0'&&c<='9')) {
				if(c=='a'||c=='e'||c=='i'||c=='o'||c=='u') {
					vc++;
				}
				else if(c==' '){
					sc++;
				}
				else if(c>='0'&&c<='9'){
					nc++;
					
				}
				else{
					cc++;
				}
			}
			else {
				splc++;
			}
		}
		System.out.println("Vovels: "+vc);
		System.out.println("Consonents: "+cc);
		System.out.println("Space: "+sc);
		System.out.println("Special Characters: "+splc);
		System.out.println("Numbers: "+nc);
		

	}

}
