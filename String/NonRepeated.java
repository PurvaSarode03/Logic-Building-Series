package String;

public class NonRepeated {
	public static void main(String[] args) {
		String str="aabcb";
		
		for(int i=0;i<str.length();i++) {
			char ch=str.charAt(i);
			int count=0;
			for(int j=0;j<str.length();j++) {
				if(str.charAt(i)==str.charAt(j)) {
					count++;
					
				}
				
			}
			if(count==1) {
				System.out.println("non-repeated char is "+ch);
			}
		}
	}

}
