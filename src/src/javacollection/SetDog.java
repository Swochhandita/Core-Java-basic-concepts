package src.javacollection;

public class SetDog {
private String Type;
private String color;
private int age;
public String getType() {
	return Type;
}
public void setType(String type) {
	Type = type;
}
public String getColor() {
	return color;
}
public void setColor(String color) {
	this.color = color;
}
public int getAge() {
	return age;
}
public void setAge(int age) {
	this.age = age;
}
@Override
public String toString() {
	return "SetDog [Type=" + Type + ", color=" + color + ", age=" + age + "]";
}

}
