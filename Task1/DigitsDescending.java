package Task1;

import java.util.*;

public class DigitsDescending {

	public static int sortDigitsDescending(int num) {
		// Convert number to array of digits
		int[] digits = new int[10]; // Max 10 digits in an int
		int count = 0;
		// Extract digits
		while (num > 0) {
			digits[count] = num % 10;
			num /= 10;
			count++;
		}
		// Simple bubble sort in descending order

		for (int i = 0; i < count - 1; i++) {
			for (int j = 0; j < count - i - 1; j++) {
				if (digits[j] < digits[j + 1]) {
					int temp = digits[j];
					digits[j] = digits[j + 1];
					digits[j + 1] = temp;
				}
			}
		}
		// Build the number from sorted digits
		int result = 0;
		for (int i = 0; i < count; i++) {
			result = result * 10 + digits[i];
		}

		return result;
	}

	public static void main(String[] args) {
		int input = 145263;
		int result = sortDigitsDescending(input);
		System.out.println("Input: " + input + " → Output: " + result);
	}
}
