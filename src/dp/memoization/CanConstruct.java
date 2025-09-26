package dp.memoization;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class CanConstruct {

    public static void main(String[] args) {
        System.out.println("Text: applepenapple, Tokens: [apple, pen] => Can construct ? "
                + canConstruct("applepenapple", Arrays.asList("apple", "pen"), new HashMap<>()));

        System.out.println("Text: catsandog, Tokens: [cats, dog, sand, and, cat] => Can construct ? "
                + canConstruct("catsandog", Arrays.asList("cats", "dog", "sand", "and", "cat"), new HashMap<>()));

        System.out.println("Text: aaaaaaa, Tokens: [a, aa, aaa] => Can construct ? "
                + canConstruct("aaaaaaa", Arrays.asList("a", "aa", "aaa"), new HashMap<>()));

        System.out.println("Text: hello, Tokens: [he, hell] => Can construct ? "
                + canConstruct("hello", Arrays.asList("he", "hell"), new HashMap<>()));

        System.out.println("Text: \"\", Tokens: [cat, dog] => Can construct ? "
                + canConstruct("", Arrays.asList("cat", "dog"), new HashMap<>()));

    }

    private static boolean canConstruct(String target, List<String> tokens, HashMap<String, Boolean> memo) {

        if(memo.containsKey(target)){
            return memo.get(target);
        }

        if(target.isEmpty()){
            return true;
        }
        for(String token : tokens){
            if(target.startsWith(token)){
                String suffix = target.substring(token.length());
                if(canConstruct(suffix,tokens, new HashMap<String, Boolean>())){
                    memo.put(target,true);
                    return true;
                }
            }
        }
        memo.put(target,false);
        return false;
    }
}
