package src.arrayofobject;

import java.util.Scanner;

public class ProductTest {
public static void main(String[] args) {
	Product pro[]= new Product[3];
	

//	p.setId(001);
//	p.setPrice(20);
//	p.setName("Toothpaste");
//	p1.setId(002);
//	p1.setPrice(30);
//	p1.setName("Toothpaste");
//	p2.setId(001);
//	p2.setPrice(20);
//	p2.setName("Toothpaste");
//	pro[0]= p;// individual object is transfered to the array container.
//	pro[1]=p1;
//	pro[2]=p2;
	Scanner sc= new Scanner(System.in);
	for(int i=0;i<pro.length;i++) {
		Product p= new Product();//?Why should we write the object inside the loop?
		System.out.println("Enter the value of product id=");
		p.setId(sc.nextInt());
		System.out.println("Enter the value of product price=");
		p.setPrice(sc.nextInt());
		System.out.println("Enter the value of product name=");
		p.setName(sc.next());
		pro[i]=p;
	}
	
	
	int total=0;
	for(Product pr:pro) {// this is used to show all the products information.
		total+=pr.getPrice();
	System.out.println(pr);
	}
	System.out.println("The total price is = "+total);
}
}
