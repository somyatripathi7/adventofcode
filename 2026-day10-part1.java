import java.util.*;

class Solution {
	static char ROBOT = '@';
	static char SHELTER = 'S';
	static char PATH = '.';
	static char CRYSTAL = '#';
	static int[][] dir = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};

	static int findClosestShelterDistance(char[][] g, int x, int y, Set<int[]> chosenShelters) {
		int n = g.length;
		int m = g[0].length;
		Queue<int[]> q = new ArrayDeque<>();
		int[][] dis = new int[n][m];
		for (int[] row : dis) {
		    Arrays.fill(row, Integer.MAX_VALUE);
		}
		q.add(new int[]{x, y, 0});
		while(!q.isEmpty()) {
			int curr_x = q.peek()[0];
			int curr_y = q.peek()[1];
			int curr_dis = q.peek()[2];
			q.poll();
			if(g[curr_x][curr_y] == SHELTER && !chosenShelters.contains(new int[]{curr_x, curr_y})) {
				chosenShelters.add(new int[]{curr_x, curr_y});
				return curr_dis;

			}
			dis[curr_x][curr_y] = curr_dis;

			for(var d: dir) {
				int new_x = curr_x + d[0];
				int new_y = curr_y + d[1];
				if(Math.min(new_x, new_y)  < 0 || new_x >= n || new_y >= m) continue; 
				if(g[new_x][new_y] == CRYSTAL || dis[new_x][new_y] < curr_dis + 1) continue;
				q.add(new int[]{new_x, new_y, curr_dis + 1});
			}
		}
		return -1;
	}

	static int help(char[][] g) {
		int ans = 0;
		int n = g.length;
		int m = g[0].length;
		List<int[]> robotsList = new ArrayList<>();
		Set<int[]> s = new HashSet();
		for(int i = 0; i < n; i++) {
			for(int j = 0; j < m; j++) {
				if(g[i][j] == ROBOT) robotsList.add(new int[]{i, j});
			}
		}
		for(var r: robotsList) {
			ans += findClosestShelterDistance(g, r[0], r[1], s);
		}
		return ans;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		List<char[][]> grids = new ArrayList<>();
		List<char[]> current = new ArrayList<>();

		while (sc.hasNextLine()) {
		    String line = sc.nextLine();

		    if (line.isBlank()) {
			if (!current.isEmpty()) {
			    grids.add(current.toArray(new char[0][]));
			    current = new ArrayList<>();
			}
		    } else {
			current.add(line.toCharArray());
		    }
		}

		if (!current.isEmpty()) {
		    grids.add(current.toArray(new char[0][]));
		}

		long ans = 1;
		for(var g: grids) {
			ans *= help(g); 
		}
		System.out.println(ans);
	}
}
