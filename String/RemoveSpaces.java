package String;

public class RemoveSpaces {
	public static void main(String[] args) {
		
		String str="abchjh jh";
		String snew="";
	
		
		for(int i=0;i<str.length();i++) {
			if(str.charAt(i)!=' ') {
				snew=snew+str.charAt(i);
				
			}
		}
		System.out.println(snew);
	}

}
