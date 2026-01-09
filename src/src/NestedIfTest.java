package src;

public class NestedIfTest {
public static void main(String[] args) {
//	------Nested if-else-------
//	if{
//		if() {
//			if() {
//				
//			}
//			else(){
//				
//			}
//		}
//		else(){
//			
//		}
//	}
//
//	else {
//		
//	}
	String citizen="nepali";
	int age=17;
	if(citizen.equals("nepali")) {
		if(age>=18) {
			System.out.println("You can vote");
		}
		else{
			System.out.println("You cannot vote");
		}
	}
	else {
		System.out.println("Invalid Citizenship");
	}
	
}
}