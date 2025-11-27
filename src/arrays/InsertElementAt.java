package arrays;

public class InsertElementAt {
	public static void main(String[] args) {
		int array1[] = {10,20,30,40,50};
		int newElement=35;
		int index=3;
		int array2[]= new int[array1.length+1];
		for(int i=0;i<index;i++) {
			array2[i]=array1[i];
		}
		array2[index]=newElement;
		for(int i=index;i<array2.length-1;i++) {
			array2[i+1]=array1[i];
		}
		for(int i:array2) {
			System.out.println(i);
		}
	}

}
