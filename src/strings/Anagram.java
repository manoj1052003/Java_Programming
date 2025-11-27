package strings;

public class Anagram {
	static void sort(char c[]) {
		for(int i=0;i<c.length;i++) {
			for(int j=0;j<c.length-1;j++) {
				if(c[j]>c[j+1]) {
					char temp=c[j];
					c[j]=c[j+1];
					c[j+1]=temp;
				}
			}
		}
	}
	static int Comp(char c1[],char c2[]) {
		for(int i=0;i<c1.length;i++) {
			if(c1[i]!=c2[i]) {
				return 0;
			}
		}
		return 1;
	}
	public static void main(String[] args) {
		String s1="heart";
		String s2="earth";
		if(s1.length()==s2.length()) {
			char c1[]=s1.toCharArray();
			char c2[]=s2.toCharArray();
			sort(c1);
			sort(c2);
			if(Comp(c1,c2)==1) {
				System.out.println("Anagram");
			}
			else {
				System.out.println("Not-Anagram");
			}
		}
		else {
			System.out.println("Not-Anagram");
		}
	}

}
