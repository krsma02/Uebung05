package h2;

import java.util.Arrays;

public class H2_main {

	public static void main(String[] args) {
		int n = 299;
		int digits = String.valueOf(n).length();
		String nString = String.valueOf(n);
		int [] a = new int[9];
		for (int i = 0; i < digits; i++) {
			a[a.length - 1 -i] = nString.charAt(digits - 1 - i) - '0';
		}
		System.out.println(Arrays.toString(a));
	}

}
