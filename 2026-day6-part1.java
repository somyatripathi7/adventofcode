import java.util.*;

class Solution {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		List<List<Integer>> g = new ArrayList<>();
		for(int i = 0; i < 2027; i++) {
			g.add(new ArrayList<>());
		}
		Map<Integer, Integer> m = new HashMap<>();

		while(sc.hasNextLine()) {
			String s = sc.nextLine();
			String[] data = s.split("[-,]");
			for(int i = 1; i < data.length; i++) {
				int u = Integer.parseInt(data[0]);
				int v = Integer.parseInt(data[i]);
				g.get(u).add(v);
				g.get(v).add(u);
				m.put(u, m.getOrDefault(u, 0) + 1);
				m.put(v, m.getOrDefault(v, 0) + 1);
			}
		}
		sc.close();

		boolean[] vis = new boolean[2027];
		int lastVisited = -1;
		Queue<Integer> q = new ArrayDeque<>();
		for(int k: m.keySet()) {
			if(m.get(k) == 2) q.add(k);
		}

		while(!q.isEmpty()) {
			int v = q.poll();
			if(vis[v]) continue;
			lastVisited = v;
			vis[v] = true;
			for(var child: g.get(v)) {
				if(!vis[child]) {
					q.add(child);
				}
			} 
		}

		System.out.println(lastVisited);

	}
}
