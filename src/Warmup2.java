public class Warmup2 {
	public static void main(String[] args) {
		int[] numbers = {-5, -2, -9};
		System.out.println(sum(numbers));
		System.out.println(max(numbers));
	}

	static int sum(int[] numbers) {
		int total = 0;

		for (int n : numbers) {
			total += n;
		}

		return total;
	}

	static int max(int[] numbers) {
		if (numbers.length == 0) {
			System.out.println("No numbers in array");
		}

		int maxNumber = numbers[0];

		for (int n : numbers) {
			if (maxNumber < n) {
				maxNumber = n;
			}
		}
		return maxNumber;
	}
}