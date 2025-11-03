package Methods;

public class classIsPalindrome {
    public static boolean isPalindrome(String str) {
     String string1 = str.replaceAll("\\s","").toLowerCase();
     String reversedString = "";
        //System.out.println(string1);
        for (int i = string1.length()-1; i >=0; i--) {
            reversedString += string1.charAt(i);
            if (string1.equals(reversedString)) {
                return true;
            }

        }
        return false;
    }

}
