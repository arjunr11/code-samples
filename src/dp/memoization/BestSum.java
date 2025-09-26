package dp.memoization;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class BestSum {
    public static void main(String[] args) {
        int nums[] = new int[]{3, 5,7,25};
        int target = 100;
        List<Integer> res = bestSum(nums, target, new HashMap<>());

        res.stream().forEach(n -> {
            System.out.println("   " + n);
        });

    }


    private static List<Integer> bestSum(int nums[], int target, HashMap<Integer, List<Integer>> memo) {
        List<Integer> bestCombinationList =null;
        if (memo.containsKey(target)) {
            return memo.get(target);
        }

        //If target is < 0, cant form any combination
        if (target < 0) {
            return null;
        }
        //If target == 0 , then the list can be formed
        if (target == 0) {
            return new ArrayList<>();
        }

        for (int num : nums) {
            int remainder = target - num;
            List<Integer> result = bestSum(nums, remainder, memo);
            if (result != null) {
                List<Integer> newList = new ArrayList<>(result);
                //If the flow comes here, it means the number is required to form the target sum
                newList.add(num);
                if(bestCombinationList == null || newList.size() < bestCombinationList.size()){
                    bestCombinationList = newList;
                }
            }
        }
        memo.put(target, bestCombinationList);
        return bestCombinationList;
    }
}
