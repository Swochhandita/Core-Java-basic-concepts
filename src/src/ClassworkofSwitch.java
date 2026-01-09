package src;

import java.util.Scanner;

public class ClassworkofSwitch {
	public static void main(String[] args) {
//		 *   Q1>  WAP to calculate total salary of following post :
//		 *   
//		 *      post         basic salary      bonus   total salary 
//		 *    ---------     --------------    -------  --------------
//		 *    MD                 230000         20%         ?
//		 *    CEO                250000         25.79%      ?
//		 *    MANAGER            176000         16 %        ?
//		 *    HELPER             145900         9%          ?
//		 *  ---------------------------------------------------
		String post="MD";
		Scanner sc= new Scanner(System.in);
		switch(post) {
		case "MD": 
			
			int salaryMD= 230000;
			double bonusMD= 0.2;
			double totalMD= salaryMD*bonusMD;
			System.out.println("The total salary of MD is="+totalMD);
			break;
		case "CEO":
			int salaryManager=250000;
			double bonusManager= 0.2579;
			double totalManager= salaryManager*bonusManager;
			
			System.out.println("The total salary of CEO is="+totalManager);
			break;
		case "Manager":
			int salaryCEO=176000;
			double bonusCEO= 0.16;
			double totalCEO= salaryCEO*bonusCEO;
			System.out.println("The total salary of the Manager is="+totalCEO);
			break;
		case "Helper":
			int salaryHelper=145900;
			double bonusHelper= 0.9;
			double totalHelper= salaryHelper*bonusHelper;
			System.out.println("The total salary of the Helper is="+totalHelper);
			break;
		default:
			System.out.println("Invalid Choice");
		}
		
	}

}
