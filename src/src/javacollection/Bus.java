package src.javacollection;

public class Bus {
private int number;
private String color;
private String model;
public int getNumber() {
	return number;
}
public void setNumber(int number) {
	this.number = number;
}
public String getColor() {
	return color;
}
public void setColor(String color) {
	this.color = color;
}
public String getModel() {
	return model;
}
public void setModel(String model) {
	this.model = model;
}
@Override
public String toString() {
	return "Bus [number=" + number + ", color=" + color + ", model=" + model + "]";
}

}
