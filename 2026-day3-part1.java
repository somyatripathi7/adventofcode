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
				for(int l = 1; l < 1000 && i+l < 1000 && j+l < 1000; l++) {
					char topLeft = arr[i][j];
					char topRight = arr[i][j+l] ;
					char bottomLeft = arr[i+l][j];
					char bottomRight = arr[i+l][j+l];
					if((topLeft == topRight) && (bottomLeft == bottomRight) && (topLeft == bottomRight))
					ans++;
				}
			}
		}
		System.out.println(ans);
	}
}
