package src.looping;

public class Print {
public static void main(String[] args) {
	int sum= 0;
	int sumeven=0;
	int sumodd=0;
	for(int i=1; i<=100;i++) {
		sum=sum+i;
		
		if(i%2==0) {
			sumeven= sumeven+i;
		}else {
			sumodd= sumodd+i;
			
		}
	}
	System.out.println("The total sum is= "+ sum);
	System.out.println("Sumeven= "+sumeven);
	System.out.println("Sumodd= "+sumodd);
}
}
