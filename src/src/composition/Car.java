package src.composition;

public class Car {
private String color;
private int price;
private String model;

void printCar() {
	System.out.println("Color = "+color);
	System.out.println("Price = "+price);
	System.out.println("Model = "+model);
	
}
//composition=> Car HAS-A Engine
 class Engine{ // this must not be public and its sub-class.
	private String engmodel;
	private int engprice;
	private int cc;
	
	void printEngine() {
		System.out.println("Eng. Model = "+ engmodel);
		System.out.println("Eng.Price = "+ engprice);
		System.out.println("CC = "+ cc);
		
	}
 }
 public static void main(String[] args) {
	Car c= new Car();
	Engine eng= c.new Engine();
	c.color="Red";
	System.out.println("The color of the car is="+c.color);
	c.model= "TS8900";
	c.price= 93839;
	eng.cc= 5000;
	eng.engmodel= "WXT640";
	eng.engprice= 90000000;
	eng.printEngine();
	c.printCar();
	
	
}
 

}
