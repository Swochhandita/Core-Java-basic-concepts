package src.javacollection;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class CollectionTest {
public static void main(String[] args) {
List<Integer> list = Arrays.asList(92,1292,29292,28992,98282,1,33);
	Collections.sort(list);
	System.out.println(list);
	Collections.reverse(list);
	System.out.println(list);
	
	
	
}
}
