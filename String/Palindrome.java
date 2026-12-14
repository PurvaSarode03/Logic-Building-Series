package String;

public class Palindrome {
	
	public void isPalin(String s) {
		boolean isPalin=true;
		
		int i=0,j=s.length()-1;
		
		while(i<j) {
			if(s.charAt(i)!=s.charAt(j)) {
				isPalin=false;
				break;
			}
			i++;
			j--;
		}
		
		System.out.println(isPalin);
		
	}
	public static void main(String[] args) {
		Palindrome palindrome= new Palindrome();
		palindrome.isPalin("level");
	}

}
