package src.inheritance;

public class MemberTest {
public static void main(String[] args) {
	Member mm= new Member();
	MemberEmployee e= new MemberEmployee();
	MemberManager m= new MemberManager();
	
	e.name="Hira";
	e.age= 35;
	e.PhoneNumber= "945653";
	e.address= "Dhapakhel";
	e.salary= 323434;
	
	m.name="Siaria";
	m.age= 36;
	m.PhoneNumber= "982443";
	m.address= "Toukhel";
	m.salary= 455464;
	
	System.out.println("Name of Employee :"+ e.name);
	System.out.println("Age of Employee :"+ e.age);
	System.out.println("Phone number of Employee :"+ e.PhoneNumber);
	System.out.println("Address of Employee :"+ e.address);
	System.out.println("Salary of Employee :"+ e.name);
	
	System.out.println("Name of Employee :"+ m.name);
	System.out.println("Age of Employee :"+ m.age);
	System.out.println("Phone Number of Employee :"+ m.PhoneNumber);
	System.out.println("Address of Employee :"+ m.address);
	System.out.println("Salary of Employee :"+ m.salary);
	
	
	
}
}
