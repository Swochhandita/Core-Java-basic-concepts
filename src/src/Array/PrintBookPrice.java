package src.Array;

import java.util.Scanner;

public class PrintBookPrice {
public static void main(String[] args) {
//	//1.WAP to store and print total,avg price of 10 books. 
//	 //2.WAP to store and  print name of 6 cities.
//	 //3.WAP to store and print odd numbers from 1 to 100.
//	 //4.WAP to store and print even numbers from 1 to 100.
//	 /*5.
//	  *     subject         Marks
//	  *     -------      ----------
//	  *     Math 			99
//	  *     English			80
//	  *     Nepali          87
//	  *     Computer        88
//	  *     Science         69
//	  *  ----------------------------
//	  *      Total          ?
//	  *      Percent        ? %
	//1)
	int bookprice[]= new int[10];
	Scanner sc= new Scanner(System.in);
	int totalprice= 0;
	System.out.println("Enter the price of the book=");
	for(int i=0; i<bookprice.length; i++) {
		
		bookprice[i]= sc.nextInt();
		totalprice = totalprice + bookprice[i];
		}
	System.out.println(totalprice);
	int average= totalprice/bookprice.length;
	System.out.println("The total price of the books = "+totalprice);
	System.out.println("The average price of the books is= "+ average);
	

}
}
