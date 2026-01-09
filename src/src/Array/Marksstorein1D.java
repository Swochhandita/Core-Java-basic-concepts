package src.Array;

public class Marksstorein1D {
public static void main(String[] args) {
//	/*5.
////	  *     subject         Marks
////	  *     -------      ----------
////	  *     Math 			99
////	  *     English			80
////	  *     Nepali          87
////	  *     Computer        88
////	  *     Science         69
////	  *  ----------------------------
////	  *      Total          ?
////	  *      Percent        ? %
	
	        String[] subjects = {"Math", "English", "Nepali", "Computer", "Science"};
	        int[] marks = {99, 80, 87, 88, 69};  // 1D array for marks

	        int total = 0;

	        System.out.println("*     Subject         Marks");
	        System.out.println("*     -------         ------");

	        // Loop through subjects and marks
	        for (int i = 0; i < marks.length; i++) {
	            System.out.printf("*     %-15s %d\n", subjects[i], marks[i]);
	            total += marks[i];
	        }

	        // Calculate percentage
	        double percent = (double) total / marks.length;

	        System.out.println("*  ----------------------------");
	        System.out.println("*     Total           " + total);
	        System.out.printf("*     Percent         %.2f %%\n", percent); // %.2f rounds to 2 decimal places
	    }
	
	
}

