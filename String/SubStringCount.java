package String;

public class SubStringCount {
	
	public static void main(String[] args) {
		
		String str="abcabcabch";
		String sub="abc";
		int count=0;
		
		for(int i=0;i<str.length()-sub.length();i++) {
		    boolean isFound=true;
		    
		    for(int j=0;j<sub.length();j++) {
		    	if(str.charAt(i+j)!=sub.charAt(j)) {
		    		isFound=false;
		    		break;
		    	}
		    }
		    if(isFound) {
		    	count++;
		    }
		}
		System.out.println(count);
		
	
	}
	
	
	}


