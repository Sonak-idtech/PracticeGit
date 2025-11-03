package Methods;

import static java.awt.SystemColor.text;

public class classCountVowels {
    public static int countVowels(String str) {
        int count = 0;
        str = str.toLowerCase();
        for (int i = 0; i < str.length(); i++) {
            char   ch = str.charAt(i);

            if (ch == 'a' || ch == 'o' || ch ==
                    'u' || ch == 'i' || ch == 'e'){
                count++;
            }
        }
        return count;
    }

}
