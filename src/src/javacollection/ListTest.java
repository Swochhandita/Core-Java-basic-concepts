package src.javacollection;

import java.util.ArrayList;// Array uses the stack for the storage
import java.util.List;

public class ListTest {
public static void main(String[] args) {
	List<String> list = new ArrayList<>();//String is a wrapper or generic class
	list.add("Nepal");
	list.add("China");
	list.add("Japan");
	list.add("Korea");
	list.add("India");
	System.out.println(list);
	list.remove(2);
	System.out.println(list);
	list.remove("India");// We can remove by using both index as well as name.
	System.out.println(list);
	//list.clear();// clear all
	System.out.println(list);
	System.out.println(list.contains("UK"));// To find the given name .
	// using lamda(->)
	list.forEach(s -> System.out.println(s));// shortcut of foreach loop in list.
	// method reference(::)
	list.forEach(System.out::println);
	List<Student> slist= new ArrayList<>();// here Student is passed for passing
	Student s1= new Student();
	Student s2= new Student();
	s1.setId(001);
	s1.setFname("Raksha");
	s1.setLname("Ghimire");
	s2.setId(002);
	s2.setFname("Riya");
	s2.setLname("Sunar");
	slist.add(s1);//add value in list.
	slist.add(s2);
	System.out.println(s1);
	System.out.println(s2);
	for( Student std:slist) {
		System.out.println(std);
	}
// quetion 2 for bus:
	List<Bus> blist= new ArrayList<>();
	Bus b1= new Bus();
	b1.setNumber(2020);
	b1.setColor("Blue");
	b1.setModel("MK-110");
	Bus b2= new Bus();
	b2.setNumber(2022);
	b2.setColor("Red");
	b2.setModel("MK-111");
	blist.add(b1);
	blist.add(b2);
//	System.out.println(b1);// this is used to print thw things in objects.
//	System.out.println(b2);
	for(Bus bus: blist) {// this loop is used to take each things from the object one by one.
		System.out.println(bus);
	}
	
// Question no 2 for book.
	List<Book> bblist= new ArrayList<>();
	Book bb1= new Book();
	bb1.setName("Kite Runner");
	bb1.setId(001);
	bb1.setAuthor("Khaled Hosseini");
	Book bb2= new Book();
	bb2.setName("Seto Dharti");
	bb2.setId(002);
	bb2.setAuthor("Amar Neupane");
	bblist.add(bb1);
	bblist.add(bb2);
	System.out.println(bb1);
	System.out.println(bb2);
	// using for loop:-
	for(Book book: bblist) {
		System.out.println(book);
	}
	
	
	
	
	
	
}
}
