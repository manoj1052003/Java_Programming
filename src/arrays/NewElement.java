package arrays;

public class NewElement {
	public static void main(String[] args) {
		int array1[] = {10,20,30,40,50};
		int newElement=60;
		int array2[]= new int[array1.length+1];
		for(int i=0;i<array1.length;i++) {
			array2[i]=array1[i];
		}
		array2[array2.length-1]=newElement;
		for(int i:array2) {
			System.out.println(i);
		}
	}

}
