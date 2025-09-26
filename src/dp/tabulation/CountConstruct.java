//Count Construct
//
//        Problem:
//        Given a target string and a list of words, return the number of ways the target can be constructed using the words from the list.
//
//        Example:
//
//        countConstruct("purple", ["purp","p","ur","le","purpl"]) → 2
//        ("purp"+"le", "p"+"ur"+"p"+"le")
//        countConstruct("abcdef", ["ab","abc","cd","def","abcd","ef","c"]) → 4

package dp.tabulation;

import java.util.Arrays;
import java.util.List;

public class CountConstruct {
    public static void main(String[] args) {

        String target = "purple";
        int dp[] = new int[target.length() + 1];

        System.out.println("Text: purple, Tokens: (\"purp\",\"p\",\"ur\",\"le\") => Can construct ? "
                + countConstruct(target, Arrays.asList("purp","p","ur","le","purpl"), dp));

    }

    private static int countConstruct(String target, List<String> list, int[] dp) {
        dp[0] = 1;

        int n = target.length();
        for(int i = 0; i<= n; i++){

                for (String token : list) {
                    int end = i + token.length();
                    // You can also specify the starting index
                    //String text = "Hello World";
                    //"Yes, from index 6 it starts with 'World'"
                    if (end <=n && target.startsWith(token,i)) {
                        dp[end] = dp[end]+dp[i];
                    }
                }


        }


        for(int i = 0; i<= n; i++) {
            System.out.print("    "+dp[i]);
        }
        System.out.println("");

        return dp[n];
    }


}
