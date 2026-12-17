package String;

public class ParenthesisChecker {
	public static void main(String[] args) {
		
		String str="(ab))a(";
		int count=0;
		
		for(int i=0;i<str.length();i++) {
			
			if(str.charAt(i)=='(') {
				count++;
			}if(str.charAt(i)==')') {
				count--;
			}
		}
		if(count==0) {
			System.out.println("yes");
		}else {
			System.out.println("Not");
		}
	}

}
