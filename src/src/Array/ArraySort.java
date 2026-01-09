package src.Array;

import java.util.Arrays;

public class ArraySort {
public static void main(String[] args) {
	int values[]= {2,41,23,4,54,54,67,8,34,90};
	Arrays.sort(values);//For sorting the values of the array we directly use the method Arrays.sort
	System.out.println(Arrays.toString(values));//if we need to only see the numbers without taking it then we use Array.toString.
Arrays.fill(values,600);//to place the value of the whole array 600
System.out.println(Arrays.toString(values));
Arrays.fill(values,3,8,300);// to place the value 300 from range 3 to 8
System.out.println(Arrays.toString(values));
int array1[]= Arrays.copyOf(values, 3);//to takeout the value of array upto 3 place
System.out.println(Arrays.toString(array1));
int array2[]=Arrays.copyOfRange(values, 4, 9);// to takeout the value of array of range 4-9
System.out.println(Arrays.toString(array2));

}
}
