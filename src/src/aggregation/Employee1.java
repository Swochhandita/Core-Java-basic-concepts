package src.aggregation;

public class Employee1 {
private int id;
private String name;
private int salary;
private Car car ;// HAS-A relationship. It is an object variable with the class type and is considered
//as a composition.


public Car getCar() {
	return car;
}
public void setCar(Car car) {
	this.car = car;
}

public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public int getSalary() {
	return salary;
}
public void setSalary(int salary) {
	this.salary = salary;
}


}
