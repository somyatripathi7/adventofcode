import java.util.*;

class Solution {
	static class Append {
		int a;
		Append(int a) {this. a = a;}
		int operation(int b) {
			return b*10 + a;
		}
		@Override 
		public String toString() {
			return  "Appending " + a;
		}
	} 

	static class Multiply {
		int a;
		Multiply(int a) {this. a = a;}
		int operation(int b) {
			return b*a;
		}
		@Override 
		public String toString() {
			return  "Multiplying " + a;
		}
	} 

	static class Divide {
		int a;
		Divide(int a) {this. a = a;}
		int operation(int b) {
			return b/a;
		}
		@Override 
		public String toString() {
			return  "Dividing " + a;
		}
	} 

	static class Substitute {
		int a;
		int b;
		Substitute(int a, int b) {this. a = a; this.b = b;}
		int operation(int x) {
		    return Integer.parseInt(String.valueOf(x)
		    .replace(String.valueOf(a), String.valueOf(b)));
		}

		@Override 
		public String toString() {
			return  "Substituting " + a + b;
		}
	} 

	static class Oct {
		int operation(int b) {
			return Integer.parseInt(Integer.toOctalString(b));
		}
		@Override 
		public String toString() {
			return  "Octal ";
		}
	} 

	static class Remove {
		int operation(int b) {
			return b/10;
		}
		@Override 
		public String toString() {
			return  "Removing ";
		}
	}

	static List<Object> parse(String s) {
		String[] data = s.substring(1, s.length() - 1).split("\\]\\s*\\[");
		List<Object> l = new ArrayList<>();
		for(int i = 0; i < data.length; i++) {
			String curr = data[i];
			if(curr.startsWith("*")) {
				l.add(new Multiply(Integer.parseInt(data[i].substring(1))));
			}
			else if(curr.startsWith("/")) {
				l.add(new Divide(Integer.parseInt(data[i].substring(1))));
			}
			else if(curr.startsWith("b")) {
				l.add(new Remove());
			}
			else if(curr.startsWith("o")) {
				l.add(new Oct());
			}
			else {
				int idx = -1;
				for(int j = 0; j < curr.length(); j++) {
					if(curr.charAt(j) == '>') {
						idx = j;
						break;
					}
				}
				if(idx == -1) {
					l.add(new Append(Integer.parseInt(curr)));
				}
				else {
					int first = Integer.parseInt(curr.substring(0, idx - 1));
					int second = Integer.parseInt(curr.substring(idx+1));
					l.add(new Substitute(first, second));
				}
			}
		}
		return l;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String s = sc.nextLine();
		sc.close();
		List<Object> l = parse(s);
		Set<Integer> possible = new HashSet<>();
		possible.add(0);
		for(int i = 0; i < 3; i++) {
			Set<Integer> newPossible = new HashSet<>(possible);
			for(int v: possible) {
				for(int j = 0; j < l.size(); j++) {
					Object op = l.get(j);
					if(op instanceof Append) {
						newPossible.add(((Append)op).operation(v));
					}
					else if(op instanceof Multiply) {
						newPossible.add(((Multiply)op).operation(v));
					}
					if(op instanceof Divide) {
						newPossible.add(((Divide)op).operation(v));
					}
					if(op instanceof Oct) {
						newPossible.add(((Oct)op).operation(v));
					}
					if(op instanceof Substitute) {
						newPossible.add(((Substitute)op).operation(v));
					}
					if(op instanceof Remove) {
						newPossible.add(((Remove)op).operation(v));
					}
				}
			}
			possible = newPossible;
		}
		int ans = 0;
		for(int p: possible)  {
			ans += p;
		}
		System.out.println(ans);
	}
}
