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
		Set<Integer> possible = new TreeSet<>();
		possible.add(0);
		for(int i = 0; ; i++) {
			Set<Integer> newPossible = new TreeSet<>(possible);
			for(int v: possible) {
				for(int j = 0; j < l.size(); j++) {
					int newValue = 0;
					Object op = l.get(j);
					if(op instanceof Append) {
						newValue = ((Append)op).operation(v);
						if(newValue < 10000) newPossible.add(newValue);
					}
					else if(op instanceof Multiply) {
						newValue = ((Multiply)op).operation(v);
						if(newValue < 10000) newPossible.add(newValue);
					}
					else if(op instanceof Divide) {
						newValue = ((Divide)op).operation(v);
						if(newValue < 10000) newPossible.add(newValue);
					}
					else if(op instanceof Oct) {
						newValue = ((Oct)op).operation(v);
						if(newValue < 10000) newPossible.add(newValue);
					}
					else if(op instanceof Substitute) {
						newValue = ((Substitute)op).operation(v);
						if(newValue < 10000) newPossible.add(newValue);
					}
					else if(op instanceof Remove) {
						newValue = ((Remove)op).operation(v);
						if(newValue < 10000) newPossible.add(newValue);
					}
				}
			}
			if(newPossible.size() == possible.size()) break;
			possible = newPossible;
		}
		long ans = 0;
		for(int p: possible)  {
			ans += p;
		}
		System.out.println(ans);
	}
}
