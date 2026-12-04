import java.util.*;;

class Solution {

	static int help(String s) {
		int n = s.length();
		for(int i = 1; i <= n; i++) {
			boolean isMatching = true;
			StringBuilder pattern = new StringBuilder(s.substring(0, i));
			for(int j = i; j < n; j+=i) {
				String match = s.substring(j, Math.min(j+i, n));
				for(int l = 0; l < Math.min(pattern.length(), match.length()); l++) {
					if(pattern.charAt(l) == match.charAt(l)) continue;
					else if(match.charAt(l) == '?') continue;
					else if(pattern.charAt(l) == '?') {
						pattern.setCharAt(l, match.charAt(l));
					}
					else {
						isMatching = false; break;
					}
				}
				if(!isMatching) break;
			} 
			if(isMatching) return i;
		}
		return n;
	}

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		StringBuilder str = new StringBuilder();
		while(scanner.hasNext()) {
			str.append(scanner.nextLine());
		}
		scanner.close();
		System.out.println(help(str.toString()));
	} 
}
