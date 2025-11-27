package arrays;

public class RemoveElementAt {
	public static void main(String[] args) {
		int array1[] = {10,20,30,35,40,50};
		int index=3;
		int array2[]= new int[array1.length-1];
		for(int i=0;i<index;i++) {
			array2[i]=array1[i];
		}
		for(int i=index;i<array2.length;i++) {
			array2[i]=array1[i+1];
		}
		for(int i:array2) {
			System.out.println(i);
		}
	}

}
