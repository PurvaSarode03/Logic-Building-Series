
package String;

public class CheckDigit {

    public static void main(String[] args) {

        String str = "567aa5";
          boolean isdigit = true;

        char[] ch = str.toCharArray();

        for(int i = 0; i < ch.length; i++) {

            if(ch[i] >= '0' && ch[i] <= '9') {

                continue;

            } else {

                isdigit = false;
                break;
            }
        }

        if(isdigit) {
            System.out.println("yes");
        } else {
            System.out.println("no");
        }
    }
}
