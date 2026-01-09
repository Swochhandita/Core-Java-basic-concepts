package src.methods;

import java.util.Scanner;

public class Multiplicationmethod {
public static void main(String[] args) {
	//2. no return type with arguments
	Scanner sc = new Scanner(System.in);// scanner is used where the value is to be given.
	System.out.println("Enter the number x= ");
	int x=sc.nextInt();
	printtable(10);
	printsum(x);
	int resultgetsum= getsum();
	System.out.println("The second sum is= "+resultgetsum );
	int resultsmallestvalue= getsmallestvalue(3, 4);
	System.out.println("The smallest number is= "+ resultsmallestvalue);
}
static void printtable(int n) {
	for(int i=1; i<=10;i++) {
		System.out.println(n+" * "+i+" = "+n*i);
	}
	}

	static void printsum(int x) {
		int sum=0;
		for(int i=1; i<=x;i++) {
		sum=sum+i;
		}
		System.out.println("Total sum= "+ sum);
}
	// return type with no argument
static int getsum() {
	int s=0;
	for(int j=1; j<10;j++) {
		s=s+j;
	}
return s;
	
}
//4. returntype with argument.
static int getsmallestvalue(int x, int y) {
	if(x<y) {
		return x;
	}else {
		return y;
	}
}
}
