public class Warmup3 {
	public static void main(String[] args) {
		int[] numbers = {4, 7, 2};
		System.out.println(average(numbers));
		printAll(numbers);
	}

	static int sum(int[] numbers) {
		int total = 0;

		for (int n : numbers) {
			total += n;
		}

		return total;
	}


	static double average(int[] numbers) {
		if (numbers.length == 0) {
			throw new IllegalArgumentException("Array is empty");
		}
		return (double) sum(numbers) / numbers.length;
	}

	static void printAll(int[] numbers) {
		for (int i = 0; i < numbers.length; i++) {
			System.out.println(i + ": " + numbers[i]);
		}
	}
}