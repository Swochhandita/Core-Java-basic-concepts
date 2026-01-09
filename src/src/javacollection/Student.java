package src.javacollection;

public class Student {
private int id;
private String Fname;
private String lname;
public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
}
public String getFname() {
	return Fname;
}
public void setFname(String fname) {
	Fname = fname;
}
public String getLname() {
	return lname;
}
public void setLname(String lname) {
	this.lname = lname;
}
@Override
public String toString() {
	return "Student [id=" + id + ", Fname=" + Fname + ", lname=" + lname + "]";
}

}
