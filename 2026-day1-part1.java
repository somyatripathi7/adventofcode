import java.util.*;

class Solution {
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		Map<Integer, Integer> m = new HashMap<>();
		PriorityQueue<int[]> q = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
		while(input.hasNextInt()) {
			int n = input.nextInt();
			m.put(n, m.getOrDefault(n, 0) + 1);
		}
		input.close();
		for(int k: m.keySet()) {
			int v = m.get(k);
			int[] element = {v, k};
			q.add(element);
			if(q.size() > 3) q.poll();
		}
		int ans = 1;
		while(!q.isEmpty()) {
			ans = ans * q.peek()[1];
			q.poll();
		}
		System.out.println(ans);
	}
}
