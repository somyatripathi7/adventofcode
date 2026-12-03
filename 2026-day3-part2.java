import java.util.*;

class Solution {
	public static void main(String[] args) {
		char[][] arr = new char[1000][1000]; 
		Scanner scanner = new Scanner(System.in);
		int c = 0;
		while(scanner.hasNext()) {
			String s = scanner.nextLine();
			for(int j = 0; j < s.length(); j++) {
				arr[c][j] = s.charAt(j);
			}
			c++;
		}
		scanner.close();
		int ans = 0;
		for(int i = 0; i < 1000; i++) {
			for(int j = 0; j < 1000; j++) {
				if(arr[i][j] != '#') continue;
				for(int y = i; y < 1000; y++) {
					for(int x = j+1; x < 1000; x++) {
						if(arr[y][x] != '#') continue;
						int horizontalDiff = x - j;
						int verticalDiff = y - i;
						int newHorizontalDiff = -1 * verticalDiff;
						int newVerticalDiff = horizontalDiff;
						int[] C = {i + newVerticalDiff, j + newHorizontalDiff};
						int[] D = {y + newVerticalDiff, x + newHorizontalDiff};
						if(Math.min(C[0], C[1]) < 0 || Math.max(C[0], C[1]) >= 1000 || Math.min(D[0], D[1]) < 0 || Math.max(D[0], D[1]) >= 1000)  
						continue;
						if(arr[C[0]][C[1]] == '#' && arr[D[0]][D[1]] == '#') {
							ans++;
						}
					}
				}
			}
		}
		System.out.println(ans);
	}
}
