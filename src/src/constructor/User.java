package src.constructor;// constructor is used to create object.

public class User {
	// instance variables(comes with object by using '.')
String username;
String password;
//// Default Constructor:(constructor does not return the value)
//User(){
//	username= "root";
//	password= "1234";
//}
//User(String un, String psw){// these un and psw are the local variables
//	username= un;
//	password= psw;
//}
User(String username, String password){// these un and psw are the local variables
	this.username= username;
	this.password= password;
	//'this' keyword represents current(which is being executed) object.
	// Using this keyword we can call :
//	a. instance variables
	//this.username;
//	b. instance methods
	//this.printUser();
//	c. constructors
	//** this();// default constructor call.
	//** this(200,300);//Parameterized constructor call.
	// same constructor cannot be used twice.
}
void printUser() {
	System.out.println("UserName= "+ username);
	System.out.println("Password= "+ password);
}
public static void main(String[] args) {
	User u= new User("Sita", "9898");
	u.printUser();
// if we need to call then above line can be directly done by:
// new user().printUser();
}

}
