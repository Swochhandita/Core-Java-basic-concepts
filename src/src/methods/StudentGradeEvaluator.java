package src.methods;

import java.util.Scanner;

public class StudentGradeEvaluator {
//	*4. Student Grade Evaluator*
//
//	*Scenario*: Input marks in 5 subjects and:
//
//	* Calculate total and average.
//	* Assign a grade:
//
//	  * 90+ = A+
//	  * 80–89 = A
//	  * 70–79 = B
//	  * Below 40 = Fail
	public static void main(String[] args) {
		gradeevaluator();
	}
	static void gradeevaluator() {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the marks of Science=");
		int science=sc.nextInt();
		System.out.println("Enter the marks of Maths=");
		int maths=sc.nextInt();
		System.out.println("Enter the marks of Social=");
		int social=sc.nextInt();
		System.out.println("Enter the marks of English=");
		int english=sc.nextInt();
		System.out.println("Enter the marks of Health=");
		int health=sc.nextInt();
		int total= science+maths+social+english+health;
		double average= (total/5);
		double result= (total/100)*5;
		System.out.println("Average= "+average);
		System.out.println("Total= "+ total);
		System.out.println("Result= "+ result);
		if(average>=90&& average<=100) {
			System.out.println("Grade= A+");
		}else if( average>=80 && average<=89) {
			System.out.println("Grade= A");
		}else if(average>=70 && average<=79) {
			System.out.println("Grade= B");
		}else if(average>=40 &&average<=69) {
			System.out.println("Grade= C ");
		}else if(average<40) {
			System.out.println("Grade = Fail");
		}
		else {
			System.out.println(" invalid inputs");
		}
	}
}