package src.Array;

public class CalculationofStaticData {
public static void main(String[] args) {
	int mat1[][]= {{40,90},{30,23},{98,32},{23,45}};
	int mat2[][]= {{4,9},{3,2},{9,3},{2,4}};
	int mat3[][]= new int[4][2];
	//addition
	for(int i=0; i<4;i++) {
		for(int j=0;j<2;j++) {
			mat3[i][j]= mat1[i][j]+mat2[i][j];
			System.out.print(mat3[i][j]+"  ");
		}
		System.out.println();
	}
}
}
