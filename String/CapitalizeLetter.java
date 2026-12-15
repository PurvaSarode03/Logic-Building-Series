package String;

public class CapitalizeLetter {
	
	public char capitalize(char ch) {
		if(ch>='a' && ch<='z') {
			int num=ch;
			ch= (char) (num-32);
		}
		return ch;
	}
	public static void main(String[] args) {
		String str="hello purva";
		char[] ch=str.toCharArray();
		CapitalizeLetter capitalizeLetter= new CapitalizeLetter();
		
		for(int i=0;i<ch.length;i++) {
			if(i==0 || i==ch.length-1) {
				ch[i]=capitalizeLetter.capitalize(ch[i]);
				
			}
			if(ch[i]==' ') {
				ch[i-1]=capitalizeLetter.capitalize(ch[i-1]);
				ch[i+1]=capitalizeLetter.capitalize(ch[i+1]);
				
				
			}
		}
		System.out.println(ch);
		
	}

}
