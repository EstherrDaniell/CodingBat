package warmup;

public class StringE {
	public boolean stringE(String str) {
		  int count =0;
		  for(int i=0; i<str.length(); i++){
		    if(str.charAt(i) == 'e'){
		      count++;
		    }
		  }
		  if(count>3){
		    return false;
		  }else if(count==0){
		    return false;
		  }else{
		    return true;
		  }
		}
}
