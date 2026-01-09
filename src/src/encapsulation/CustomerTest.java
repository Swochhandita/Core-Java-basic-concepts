package src.encapsulation;

import java.util.Scanner;

public class CustomerTest {
public static void main(String[] args) {
	Scanner sc= new Scanner(System.in);
	Customer c= new Customer();
	System.out.println("Enter the name of customer:");
	c.setName(sc.nextLine());
	System.out.println("Enter the id of customer:");
	c.setId(sc.nextInt());
	System.out.println("Enter the city of customer:");
	c.setCity(sc.next());
	System.out.println("Enter the phone of customer:");
	c.setPhone(sc.next());
	
	
	System.out.println(c);
//	System.out.println(c.getName());// we have to use methods for the encapsulated data.
//	System.out.println(c.getId());
//	System.out.println(c.getCity());
//	System.out.println(c.getPhone());
}

}
