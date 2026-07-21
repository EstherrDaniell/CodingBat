package warmup;

public class BackAround {
	public String backAround(String str) {
		  int n = str.length()-1;
		  char c = str.charAt(n);
		  return c+str+c;
		}
}
