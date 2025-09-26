package dp.memoization;

import java.util.*;

public class AllConstruct {
    public static void main(String[] args) {

//        List<List<String>> resList = allConstruct("abcdef", Arrays.asList("ab", "abc", "cd", "def", "abcd", "ef", "c"), new HashMap<>());
//        resList.stream().forEach(lst -> lst.stream().forEach(token -> {
//            System.out.println(" Token "+token);
//        }));
        System.out.println("Text: abcdef,=> Can construct ? "
                + allConstruct("abcdef", Arrays.asList("ab","abc","cd","def","abcd","ef","c"), new HashMap<>()));

    }

    private static List<List<String>> allConstruct(String target, List<String> tokens,
                                                   Map<String, List<List<String>>> memo) {
        if (memo.containsKey(target)) return memo.get(target);
        if (target.isEmpty()) return new ArrayList<>(Arrays.asList(new ArrayList<>()));

        List<List<String>> totalWays = new ArrayList<>();

        for (String word : tokens) {
            if (target.startsWith(word)) {
                String suffix = target.substring(word.length());
                List<List<String>> suffixWays = allConstruct(suffix, tokens, memo);

                for (List<String> way : suffixWays) {
                    List<String> newWay = new ArrayList<>();
                    newWay.add(word);
                    newWay.addAll(way);
                    totalWays.add(newWay);
                }
            }
        }

        memo.put(target, totalWays);
        return totalWays;
    }
}
