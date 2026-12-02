import java.util.*;

class Solution {
	public static void main(String[] args) {
		String optimumPath = "vbgyo";
		Map<Character, Integer> pos = new HashMap<>();
		String pattern = "roygbv";
		for(int i = 0; i < pattern.length(); i++) {
			pos.put(pattern.charAt(i), i);
		}
		Scanner scanner = new Scanner(System.in);
		String str = scanner.next();
		scanner.close();
		Map<Character, Integer> m = new HashMap<>();
		for(int i = 0; i < str.length(); i++) {
			m.put(str.charAt(i), m.getOrDefault(str.charAt(i), 0) + 1);
		}
		int ans = 0, prev = 0;
		for(int i = 0; i < optimumPath.length(); i++) {
			char ch = optimumPath.charAt(i);
			int c = m.getOrDefault(optimumPath.charAt(i), 0);
			if(c == 0) continue;
			if(prev < pos.get(ch)) {
				ans += (c-1) * 6 + pos.get(ch) - prev;
			}
			else {
				ans += 6 - prev + pos.get(ch);
				ans += (c-1) * 6;
			}
			prev = pos.get(ch);
		}
		ans += m.getOrDefault('r', 0) * 6;
		System.out.println(ans);
	}
}
