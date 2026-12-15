package String;

public class RepetitiveChar {
	public static void main(String[] args) {
		String str= "hellle";
		char[] ch=str.toCharArray();
		
		for(int i=0;i<ch.length;i++) {
			if(ch[i]==' ') {
				continue;
			}
			int count=0;
			
			for(int j =i+1;j<ch.length;j++) {
				if(ch[i]==ch[j]) {
					ch[j]=' ';//Replace the repeated character with a space.
					count++;
				}
			}
			if(count>0) {
				System.out.println(ch[i]+" repeated "+count+" times ");
			}
		}
		
		
	}

}
