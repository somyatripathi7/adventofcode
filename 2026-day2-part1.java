import java.util.*;

class Solution {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		String str = scanner.next(); 
		scanner.close();
		Map<Character, Integer> m = new HashMap<>();
		String s = "roygbv";
		for(int i = 0; i < s.length(); i++) {
			m.put(s.charAt(i), i);
		}
		int ans = 0, prev = 0;
		for(int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			if(m.get(ch) > prev) {
				int steps = m.get(ch) - prev;
				ans += steps;
			}
			else {
				int steps = 6 - prev + m.get(ch);
				ans += steps; 
			}
			prev = m.get(ch);
		}
		System.out.println(ans);
	}
}
