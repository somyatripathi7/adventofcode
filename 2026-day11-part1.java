import java.math.BigInteger;
import java.util.Scanner;

class Solution {
	public static void main(String[] args) {
		BigInteger accumulator = BigInteger.valueOf(2026);
		try (Scanner input = new Scanner(System.in)) {
			while (input.hasNextLine()) {
				String line = input.nextLine().strip();
				if (line.isEmpty()) {
					continue;
				}

				String[] tokens = line.split("\\s+");
				if (tokens.length == 9) {
					BigInteger threshold = new BigInteger(tokens[8]);
					int comparison = accumulator.compareTo(threshold);
					boolean shouldRun = tokens[7].equals("<") ? comparison < 0 : comparison > 0;
					if (!shouldRun) {
						continue;
					}
				}

				boolean isAddition = tokens[2].equals("acc");
				BigInteger operand = new BigInteger(tokens[isAddition ? 4 : 2]);
				accumulator = isAddition ? accumulator.add(operand) : operand.subtract(accumulator);
			}
		}
		System.out.println(accumulator);
	}
}
