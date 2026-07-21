package warmup;

public class Close10 {
	public int close10(int a, int b) {
		  int c = Math.abs(10-a);
		  int d = Math.abs(10-b);
		  if(c<d){
		    return a;
		  }else if(c==d){
		    return 0;
		  }else{
		    return b;
		  }
		}
}
