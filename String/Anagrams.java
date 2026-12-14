package String;

import java.util.Arrays;

//a string formed by rearranging all the characters of another string,
//using every original character the exact same number of times 

public class Anagrams {
	public void isAna(String a,String b) {
		char[] c1=a.toCharArray();
		char[] c2= b.toCharArray();
		
		Arrays.sort(c1);
		Arrays.sort(c2);
		boolean isana=true;
		
	for(int i=0;i<c1.length;i++) {
		if(c1[i]!=c2[i]) {
			isana=false;
			break;
		}
	}
	if(isana) {
		System.out.println("Strings is anagrams");
	}else {
		System.out.println("not");
	}
	}
	public static void main(String[] args) {
		Anagrams anagrams= new Anagrams();
		anagrams.isAna("tea", "eat");
	}

}
