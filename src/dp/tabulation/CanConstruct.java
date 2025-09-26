//Can Construct
//
//        Problem:
//        Given a target string and a list of words, return true if the target can be constructed by concatenating elements of the word list.
//
//        Words may be reused.
//
//        Return false if not possible.
//
//        Example:
//
//        canConstruct("abcdef", ["ab","abc","cd","def","abcd"]) → true   ("abc"+"def")
//        canConstruct("skateboard", ["bo","rd","ate","t","ska","sk","boar"]) → false
package dp.tabulation;

import java.util.Arrays;
import java.util.List;

public class CanConstruct {
    public static void main(String[] args) {

        String target = "catsanddog";
        boolean dp[] = new boolean[target.length() + 1];
        System.out.println("Text: catsandog, Tokens: [cats, dog, sand, and, cat] => Can construct ? "
                + canConstruct(target,Arrays.asList("cats", "dog", "sand", "and", "cat"),dp));

    }

    private static boolean canConstruct(String target, List<String> list, boolean[] dp) {

        dp[0] = true;

        int n = target.length();
        for(int i = 0; i<= n; i++){
            if(dp[i]) {
                for (String token : list) {
                    int end = i + token.length();
                    // You can also specify the starting index
                    //String text = "Hello World";
                    //"Yes, from index 6 it starts with 'World'"
                    if (end <=n && target.startsWith(token,i)) {
                        dp[end] = true;
                    }
                }

            }
        }


        return dp[n];
    }



}
