package warmup;

public class Front22 {
	public String front22(String str) {
		  if(str.length() <=2){
		    return str+str+str;
		  }
		  String fr = str.substring(0,2);
		  return fr+str+fr;
		}
}
