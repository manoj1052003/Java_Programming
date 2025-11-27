package arrays;
import java.util.Scanner;
public class A {

	public static void main(String[] args) {
		@SuppressWarnings("resource")
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of array : ");
		int size = sc.nextInt();
		int a[]= new int[size];
		System.out.println("Array has been created with size:"+ a.length);
		System.out.println("Enter the elements into the array:");
		for(int i=0;i<a.length;i++) {
			a[i] = sc.nextInt();
		}
		System.out.println("Elements of array are :");
		for(int i :a) {
			System.out.print(i + ",");
		}

	}

}
