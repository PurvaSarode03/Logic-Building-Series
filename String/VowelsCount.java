package String;

public class Vowels {

	public void checkVow(String s) {
		int count=0;
		s.toLowerCase();
		
		for(char ch:s.toCharArray()) {
//          - indexOf(ch) searches for the character inside "aeiou".
//			- If found, it returns its index (0 to 4).
//			- If not found, it returns -1.
//			- != -1 means the character is a vowel.
			if("aeiou".indexOf(ch)!=-1) {
				count++;
				
			}
		}
		System.out.println(count);
	}
	public static void main(String[] args) {
		Vowels vowels= new Vowels();
		vowels.checkVow("hello");
	}

}
