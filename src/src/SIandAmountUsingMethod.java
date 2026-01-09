package src;

public class SIandAmountUsingMethod {
//	 Q>  SI and Amount using following methods:
//		   *      a> input
//		   *      b> processing
//		   *      c> output 
	public static void main(String[] args) {
	input();
	}
	static void input() {
		int p= 1000;
		int r= 20;
		int t= 12;
		processing(p,r, t);
	}
		static void processing(int p, int r, int t) {
			double SI= (p*t*r)/100;
			double amount= p+SI;
			output( SI, amount);
			
		}
		static void output( double SI, double amount) {
			System.out.println("The SI is given as="+ SI);
			System.out.println("The amount is given as= "+ amount);
		}
}
