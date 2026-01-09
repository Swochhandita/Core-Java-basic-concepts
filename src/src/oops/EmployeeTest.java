package src.oops;

public class EmployeeTest {
//	Robert        1994      			64C- WallsStreat
//	Sam           2000      			68D- WallsStreat
//	John 		  1999 				26B- WallsStreat 
public static void main(String[] args) {
	Employee em1= new Employee();
	Employee em2= new Employee();
	Employee em3= new Employee();
	em1.name= "Robert";
	em1.yearofjoining= 1994;
	em1.address="64C-WallsStreat";
	em2.name= "Sam";
	em2.yearofjoining= 2000;
	em2.address="68D-WallsStreat";
	em3.name= "John";
	em3.yearofjoining= 1999;
	em3.address="26B-WallsStreat";
	System.out.println("name\t\tyearofjoining\t\t\taddress");
	em1.printinfo();
	em2.printinfo();
	em3.printinfo();
	
	

	
}
}
