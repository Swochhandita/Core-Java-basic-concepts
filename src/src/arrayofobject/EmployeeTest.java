package src.arrayofobject;

import java.util.Scanner;

public class EmployeeTest {
public static void main(String[] args) {
	Employee emp[]= new Employee[3];
	Scanner sc= new Scanner(System.in);
	
	for(int i=0;i<emp.length;i++) {//{id,name,company,salary,department,post,city):
		Employee e= new Employee();
		System.out.println("Enter the id = ");
		e.setId(sc.nextInt());
		System.out.println("Enter the name = ");
		e.setName(sc.next());
		System.out.println("Enter the company = ");
		e.setCompany(sc.next());
		System.out.println("Enter the salary = ");
		e.setSalary(sc.nextInt());
		System.out.println("Enter the department = ");
		e.setDepartment(sc.next());
		System.out.println("Enter the post = ");
		e.setPost(sc.next());
		System.out.print("Enter the city = ");
		e.setCity(sc.next());
		
		emp[i]=e;
		
	}
	// a> find total salary of employee.
	int totalsalary=0;
	for(Employee emplo: emp) {
		System.out.println(emplo);
		totalsalary+=emplo.getSalary();
		}
System.out.println("Total Salary= "+ totalsalary);


//b> print employees of IT department.
	for(int i=0;i<emp.length;i++) {
		if(emp[i].getDepartment().equals ("IT")) {
			System.out.println(emp[i].getName());
		}
	}
//c> count employees of Admin department.
	int count=0;
	for(int i=0;i<emp.length;i++) {
		if(emp[i].getDepartment().equals("Admin")) {
			count++;
		}
	}
	System.out.println(count);

//d> count and print employees of particular city.
	
	System.out.println("Enter the name of the city= ");
	String c=sc.next();
	int count1 = 0;
	for(Employee e : emp) {
		if (e.getCity().equals(c)) {
			System.out.println(e);
			count1++;
		}
	}
	System.out.println("The count of the employee of particular city is  "+count1); 
	
//e> calculate total salary of particular department.
	System.out.println("Enter the particular department= ");
	String d= sc.next();
	int totaldepsalary=0;
	for(int i=0;i<emp.length;i++) {
		if (emp[i].getDepartment().equals(d)) {
			totaldepsalary+=emp[i].getSalary();
		}
	}
	System.out.println("Total salary of the particular department is = "+ totaldepsalary);
	
//	f> find highest and lowest salary of employee.
	int highsalary= emp[0].getSalary();
	int lowsalary= emp[0].getSalary();
	for(int i=1;i<emp.length;i++) {
		if(emp[i].getSalary()>highsalary) {
			highsalary= emp[i].getSalary();
		}
		if(emp[i].getSalary()<lowsalary) {
			lowsalary= emp[i].getSalary();
		}
	}
	System.out.println("The highest salary is :"+highsalary+" and the lowest salary is ="+lowsalary);
}
}
