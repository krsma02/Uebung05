package p3;
import java.util.Arrays;
public class P3_main {

	public static void main(String[] args) {
		int[][] matrix = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
		/*for (int i = 0; i < matrix.length; i++) {
			for (int j = 0; j < matrix.length; j++) {
				matrix[i][j]++;
			}
		}
		
		System.out.println(Arrays.deepToString(matrix)); */
		/*int summe = 0;
		for (int i = 0; i < matrix.length; i++) {
			for (int j = 0; j < matrix.length; j++) {
				summe += matrix[i][j];
			}
	}	
		System.out.println("Die Summe aller Elemente des Arrays Matrix ist: " +summe); */
		int[][] temp = new int[matrix.length][];
		for (int i = 0; i < matrix.length; i++) {
			temp[i] = matrix[i].clone();
		}
		for (int i = 0; i < matrix.length; i++) {
			for (int j = 0; j < matrix.length; j++) {
				matrix[i][j] = temp[temp.length - 1 - j][i];
			}
		}
		System.out.println(Arrays.deepToString(matrix));
	}
}
