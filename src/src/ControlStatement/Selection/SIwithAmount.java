package src.ControlStatement.Selection;

public class SIwithAmount {
	public static void main(String[] args) {
		int p= 1000;
		int r= 4;
		int t= 8;
		if(p!=0 && t!=0 && r!=0) {
			int SI= (p*t*r)/100;
			int Amount= p+SI;
			System.out.println("The value of SI is = "+ SI+ " and the value of the amount is = "+ Amount);
			
		}
	}

}
