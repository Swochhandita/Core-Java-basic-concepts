package src.javacollection;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class MapTest {
public static void main(String[] args) {
	// subject- map pair
//	Map<String, Integer> map= new HashMap<>();
//	Map<String, Integer> map= new TreeMap<>();
//
//	
//	map.put("Math", 90);
//	map.put("English",70);
//	map.put("Social",80);
//	map.put("Science",98);
//	map.put("Nepali",89);
//	System.out.println(map);
//	System.out.println(map.keySet());
//	System.out.println(map.values());
//	for(String key : map.keySet()) {
//		System.out.println(key +" = "+ map.get(key));
//	}
	/*Q Solve following using maps:
	 * Subject		t1	t2	t3	Total		Percentage	remarks
	 * Math			88	68	78	?				?			?
	 * Nepali		77	80	70	?				?			?
	 * Computer		60	80	80	?				?			?
	 * 
	 * HINT:
	 * Map<String,List<Integer>> map = new HashMap<>();
	 * map.put("Math", List.of(88, 68, 78);
	 */
	//Solution:
	Map<String,List<Integer>> result= new HashMap<>();
	System.out.println("Subject t1 t2 t3 total percentage remarks");
	result.put("Maths", List.of(88,68,78));
	result.put("Nepali", List.of(77,80,70));
	result.put("Computer", List.of(60,80,80));
	
	for(String m:result.keySet()) {
		System.out.println(m+"		"+result.get(m));
	}
	
	
}
}
