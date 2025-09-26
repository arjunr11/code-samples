//All Construct
//
//        Problem:
//        Given a target string and a list of words, return a 2D array containing all possible ways to construct the target string.
//
//        Each element in the array is one possible list of words.
//
//        Example:
//
//        allConstruct("purple", ["purp","p","ur","le","purpl"]) →
//        [
//        ["purp","le"],
//        ["p","ur","p","le"]
//        ]

package dp.tabulation;

import java.util.*;

public class AllConstruct {
    public static void main(String[] args) {
        String target = "abcdef";
        List<String> wordBank =  Arrays.asList("ab","abc","cd","def","abcd","ef","c");

        List<List<String>> result = allConstruct(target, wordBank);

        System.out.println("All possible ways:");
        for (List<String> way : result) {
            System.out.println(way);
        }
    }

    private static List<List<String>> allConstruct(String target, List<String> wordBank) {
        int n = target.length();

        // dp[i] = list of ways to construct substring target[0..i)
        List<List<List<String>>> dp = new ArrayList<>(n + 1);

        // initialize dp with empty lists
        for (int i = 0; i <= n; i++) {
            dp.add(new ArrayList<>());
        }

        // base case: empty string has one way = []
        dp.get(0).add(new ArrayList<>());

        for (int i = 0; i <= n; i++) {
            if (!dp.get(i).isEmpty()) {
                for (String word : wordBank) {
                    int end = i + word.length();
                    if (end <= n && target.startsWith(word, i)) {
                        for (List<String> way : dp.get(i)) {
                            List<String> newWay = new ArrayList<>(way);
                            newWay.add(word);
                            dp.get(end).add(newWay);
                        }
                    }
                }
            }
        }

        return dp.get(n);
    }
}
