package warmup;

public class Endup {
	public String endUp(String str) {
		  if(str.length()>3){
		    String s = str.substring(0,str.length()-3);
		    String st = str.substring(str.length()-3);
		    String h = st.toUpperCase();
		    return s+h;
		  }
		  else{
		    str = str.toUpperCase();
		    return str;
		  }
		}
}
