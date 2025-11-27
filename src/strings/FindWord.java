package strings;
public class FindWord {
	static boolean search(String sa[],String f) {
		for(int i=0;i<sa.length;i++) {
			if(f.equals(sa[i])) {
				return true;
			}
		}
		return false;
	}
	

	public static void main(String[] args) {
		String s="India is my country";
		String f="country";
		String sa[]=s.split(" ");
		if(search(sa,f)) {
			System.out.println("Word Found");
		}
		else {
			System.out.println("Word Not Found");
		}
	}

}
