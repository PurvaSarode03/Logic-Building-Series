package String;

public class ReverseOrder {
	public static void main(String[] args) {
		String str="java is very easy";
		String rev="";
		String word="";
	
		
		for(int i=str.length()-1;i>=0;i--) {
			if(str.charAt(i)!=' ') {
				word=word+str.charAt(i);
			}else {
				rev=rev+word+' ';
				word="";
			}
		}
		rev=rev+word;       //Because there is no space before Java to trigger the else block.
		System.out.println(rev);
		
	}

}
