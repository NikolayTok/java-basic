public class Stats {
	public static void main(String[] args) {
		int[] nums = {-5, -2, -9};
		System.out.println("sum: " + getSum(nums));
		System.out.println("max number: " + max(nums));
		System.out.println("Average number: " + average(nums));
		printAll(nums);
	}

	static int getSum(int[] numbers) {
		int total = 0;
		for (int n : numbers) {
			total += n;
		}
		return total;
	}

	static int max(int[] numbers) {
		if (numbers.length == 0) {
			throw new IllegalArgumentException("Array is empty");
		}
		int maxNumber = numbers[0];
		for (int n : numbers) {
			if (maxNumber < n) {
				maxNumber = n;
			}
		}

		return maxNumber;
	}

	static double average(int[] numbers) {
		if (numbers.length == 0) {
			throw new IllegalArgumentException("Array is empty");
		}
		double averageNumber = (double) getSum(numbers) / numbers.length;
		return averageNumber;
	}

	static void printAll(int[] numbers) {
		for (int i = 0; i < numbers.length; i++) {
			System.out.println(i + ":" + numbers[i] );
		}
	}
}