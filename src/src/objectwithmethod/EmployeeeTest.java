package src.objectwithmethod;

public class EmployeeeTest {
public static void main(String[] args) {
	
	
//	for(int i= 0;i<empp.length;i++) {
//		Employeee e= new Employeee();//we can create multiple objects like this but only if we store it somewhere wlse like array.
//		e.setId(9889);
//		e.setFname("Hira");
//		e.setLname("Bahadur");
//		e.setSalary(899999);
//		e.setAge(23);
//		empp[i]=e;
//}
	
	
	EmployeeeTest t= new EmployeeeTest();
	Employeee[] employees= t.getEmployeeeData();
	t.printEmployeee(employees);
//	
	
	
	
}
// object as parameter.		
void printEmployeee(Employeee[] employees) {
	for(Employeee e: employees) {
	System.out.println("ID = "+e.getId());
	System.out.println("First name = "+e.getFname());
	System.out.println("Last name = "+e.getLname());
	System.out.println("Salary = "+e.getSalary());
	System.out.println("Age = "+e.getAge());
	System.out.println(e);
	}
	}
 //object as return type:
Employeee[] getEmployeeeData() {
	Employeee empp[]= new Employeee[3];
	for(int i=0; i<empp.length;i++) {
		Employeee e= new Employeee();
		e.setId(9889);
		e.setFname("Hira");
		e.setLname("Bahadur");
		e.setSalary(899999);
		e.setAge(23);
		empp[i]=e;
	}
	return empp;
}

}
/*
 *Array of object as parameter.
 *Array of object as return type.
 * 
 */
