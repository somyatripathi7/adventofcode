import java.util.*;

class Solution {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String seed = "";
		int start = 0, length = 0;
		for(int i = 0; i < 3; i++) {
			String[] data = sc.nextLine().split("[:]");
			if(i == 0) {
				seed = data[1];
			}
			else if(i == 1) {
				start = Integer.parseInt(data[1].substring(1));
			}
			else {
				length = Integer.parseInt(data[1].substring(1));
			}
		}

		StringBuilder str = new StringBuilder(seed);
		int i = 1;
		while(str.length() < start + length - 1) {
			StringBuilder suffix = new StringBuilder(str.substring(i, i+i)).reverse();
			str.append(suffix);
			i++;
		}
		System.out.println(str.substring(start, start + length));
	}
}
