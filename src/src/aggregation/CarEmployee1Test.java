package src.aggregation;

public class CarEmployee1Test {
public static void main(String[] args) {
	Car c= new Car();
	c.setColor("Blue");
	c.setCompany("Tesla");
	c.setPrice(10000000);
	c.setModel("TS8900");
	Employee1 emp = new Employee1();
	emp.setId(373392);
	emp.setName("Rozi Thapa");
	emp.setSalary(100000);
	emp.setCar(c);
	
	System.out.println("ID = "+emp.getId());
	System.out.println("Name = "+emp.getName());
	System.out.println("Salary  = "+emp.getSalary());
	System.out.println("----------Car Info-----------");
	System.out.println("Color = "+ emp.getCar().getColor());
	System.out.println("Company = "+ emp.getCar().getCompany());
	System.out.println("Price = "+ emp.getCar().getPrice());
	System.out.println("Model = "+ emp.getCar().getModel());
	
	
}
}
