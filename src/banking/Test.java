package banking;

import java.util.Scanner;

public class Test {
 public static void main(String[] args) {
    
     Scanner scanner = new Scanner(System.in);

     Bank b = new Bank();

     System.out.println("Welcome to Banking App Account Creation.");


     System.out.print("Enter your name: ");
     b.setname(scanner.nextLine());

     System.out.print("Enter your phone number: ");
     b.setphno(scanner.nextLong());


     System.out.print("Enter your email ID: ");
     b.setemail(scanner.nextLine());

     System.out.print("Enter your Aadhar number: ");
     b.setaadharNo(scanner.nextLong());


     System.out.print("Create a password: ");
     String createdPassword = scanner.nextLine();
     b.setPassword(createdPassword);


     System.out.println("\n--- Account Details ---");
     System.out.print("Enter the password to view account details: ");
     String enteredPassword = scanner.nextLine();

     if (b.getPassword().equals(enteredPassword)) {
         System.out.println("Login successful!");
         System.out.println("Name: " + b.getname());
         System.out.println("Phone Number: " + b.getphno());
         System.out.println("Email ID: " + b.getemail());
         System.out.println("Aadhar Number: " + b.getaadharNo());
         System.out.println("Password: " + b.getPassword());
     } else {
         System.out.println("Invalid Password");
     }

     // Close the scanner to prevent resource leaks.
     scanner.close();
 }
}
