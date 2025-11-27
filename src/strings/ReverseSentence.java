package strings;
public class ReverseSentence {
	public static void main(String[] args) {
		String sen="India is my country";
		String a[]=sen.split(" ");
		for(int i=0;i<a.length;i++) {
			String s=a[i];
			for(int j=s.length()-1;j>=0;j--) {
				System.out.print(s.charAt(j));
			}
			System.out.print(" ");
		}
	}

}