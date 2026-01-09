package src.assignmentAR;

import java.util.Scanner;

public class CalculatorusingSwitch {
public static void main(String[] args) {
	
	Scanner sc= new Scanner(System.in);
	 System.out.println("Enter then first number= ");
     int a= sc.nextInt();
     System.out.println("Enter the second number= ");
     int b= sc.nextInt();
     System.out.println("Enter the character= ");
     char c= sc.next().charAt(0);
     switch(c){
         case '*':
             System.out.println(a*b);
             break;
         case '+':
             System.out.println(a+b);
             break;
         case '-':
             System.out.println(a-b);
             break;
         case '%':
             System.out.println(a%b);
             break;
         case '/':
             System.out.println(a/b);
             break;
         default :
             System.out.println("Invalic choice");
     }
}
}
