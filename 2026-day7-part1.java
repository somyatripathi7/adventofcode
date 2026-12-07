import java.util.*;;
class Solution {
	static int[] dfs(String v, Map<String, List<String>> g, Map<String, List<Integer>> pos) {
		int x = 0, y = 0;
		if(pos.get(v) != null) {
			List<Integer> l = pos.get(v);
			if(l.get(0) == 0) {
				x = l.get(1);
				y = l.get(2);
			}
			else {
				int[] childPos = dfs(g.get(v).get(0), g, pos);
				x = l.get(1) + childPos[0];
				y = l.get(2) + childPos[1];
			}
		}
		else {
				int[] a = dfs(g.get(v).get(0), g, pos);
				int[] b = dfs(g.get(v).get(1), g, pos);
				x = (a[0] + b[0]) / 2;
				y = (a[1] + b[1]) / 2;
		}
		int[] ans = {x, y};
		List<Integer> l = new ArrayList<>();
		l.add(0); l.add(x); l.add(y);
		pos.put(v, l);
		return ans;
	}


	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		Map<String, List<String>> g = new HashMap<>();
		Map<String, List<Integer>> pos = new HashMap<>();
		//0, x, y - means it is present there
		//1, x, y - means it is (x,) from child
		while(sc.hasNextLine()) {
			String s = sc.nextLine();
			if(s.isBlank()) continue;
			String[] data = s.split("[ ,]");
			if(s.contains("between")) {
				List<String> child = new ArrayList<>();
				child.add(data[3]); child.add(data[5]);
				g.put(data[0], child);
			}
			else if(s.contains("at")) {
				List<Integer> l = new ArrayList<>();
				l.add(0);
				l.add(Integer.parseInt(data[3]));
				l.add(Integer.parseInt(data[4]));
				pos.put(data[0], l);
			}
			else {
				List<Integer> l = new ArrayList<>();
				l.add(1);
				String x = data[2].startsWith("+") ? data[2].substring(1) : data[2];
				String y = data[3].startsWith("+") ? data[3].substring(1) : data[3];
				l.add(Integer.parseInt(x));
				l.add(Integer.parseInt(y));
				pos.put(data[0], l);

				List<String> child = new ArrayList<>();
				child.add(data[5]);
				g.put(data[0], child);
			}

		}

		String target = "SHOVEL";
		int[] ans = dfs(target, g, pos);
		System.out.println(ans[0] + "," + ans[1]);


	}
}
