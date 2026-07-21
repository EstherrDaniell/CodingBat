package warmup;

public class Intmax {
	public int intMax(int a, int b, int c) {
		  if(a>b&&a>c){
		    return a;
		  }else if(b>a&&b>c){
		    return b;
		  }else{
		    return c;
		  }
		}
}
