package dp.memoization;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class CountConstruct {
    public static void main(String[] args) {
        System.out.println("Text: putple, Tokens: [p, ur,p,le] => Can construct ? "
                + countConstruct("purple", Arrays.asList("purp","p","ur","le"), new HashMap<>()));
    }

    private static int countConstruct(String target, List<String> tokens, HashMap<String, Integer> memo) {

        if(memo.containsKey(target)) {
            return memo.get(target);
        }


        if(target.isEmpty()) {
            return 1;
        }

        int totalCount = 0;

        for (String token : tokens){
            if(target.startsWith(token)){
                totalCount = totalCount + countConstruct(target.substring(token.length()),tokens,memo);
            }

        }

        memo.put(target,totalCount);
        return totalCount;
    }


}
