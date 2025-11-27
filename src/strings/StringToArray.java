package strings;

import java.util.Arrays;

public class StringToArray {

	public static void main(String[] args) {
		String a="manoj" ;
		char b[]= new char[a.length()];
		for(int i=0;i<a.length();i++) {
			b[i]=a.charAt(i);
		}
		System.out.println(Arrays.toString(b));
		String ss= new String(b);
		System.out.println(ss);

	}

}
