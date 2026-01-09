package src.javacollection;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class SetTest {
public static void main(String[] args) {
//	Set<String> set = new HashSet<>();
//	Set<String> set = new TreeSet<>();
	Set<String> set = new LinkedHashSet<>();
	
	set.add("Java");
	set.add("Python");
	set.add("Java");
	set.add("Php");
	set.add("Sql");
	set.add("Android");
	System.out.println(set);
	/* Question:
	 * ->Dog
	 */
	Set<SetDog> dog= new HashSet<>();// linkedhashset will maintain the inserted order of the names.
	SetDog d1= new SetDog();
	SetDog d2= new SetDog();
	d1.setType("Pug");
	d1.setAge(2);
	d1.setColor("grey");// the object d2 also have the same values as d1 to shoe there is no repetition
	d2.setType("Golden retriver");
	d2.setAge(3);
	d2.setColor("golden");
	dog.add(d1);
	dog.add(d2);
	System.out.println(dog);
	/* Question 2
	 * ->User
	 */
	Set<SetUser> user = new HashSet<>();
	SetUser u1= new SetUser();
	SetUser u2= new SetUser();
	u1.setId(001);
	u1.setUsername("RaviThapa");
	u1.setPassword("38949w0dn");
	u2.setId(001);
	u2.setUsername("RaviThapa");
	u2.setPassword("38949w0dn");
	user.add(u1);
	user.add(u2);
	for(SetUser su: user) {
	System.out.println(su);
	}
}
}
