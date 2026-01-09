package src.encapsulation;

public class Customer {
private int id;
private String name;
private String city;
private String phone;
// to get these methods simply right click and press source and getter and setter methods.
public int getId() {
	return id;
}
public void setId(int  id) {
	this.id = id;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public String getCity() {
	return city;
}
public void setCity(String city) {
	this.city = city;
}
public String getPhone() {
	return phone;
}
public void setPhone(String phone) {
	this.phone = phone;
}
@Override// right click then source and to string
public String toString() {
	return "Customer [id=" + id + ", name=" + name + ", city=" + city + ", phone=" + phone + "]";
}


}
