package p2;

public class P2_main {

	public static void main(String[] args) {
		int[] numbers =  {1,-8000,5};
		int max = numbers[0];
		int minIndex = 0;
		for (int i = 0; i < numbers.length; i++) {
			if (max < numbers[i]) {
				minIndex = i;
			}
			if (max <= numbers[i]) {
				max = numbers[i];
			}
		}
		System.out.println("Die größte Zahl ist: " +max);
		System.out.println("Der kleinste Index, die den Wert aus max enthält ist: " +minIndex);
	}

}
