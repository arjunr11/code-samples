package dp.memoization;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class HowSum {
    public static void main(String[] args) {
        int nums[] = new int[] {3,4};
        int target = 8;
        List<Integer> res= howSum(nums,target,new HashMap<>());

        res.stream().forEach(n -> {
            System.out.println("   "+n);
        });

    }

    private static List<Integer> howSum(int nums[], int target, HashMap<Integer,List<Integer>> memo ) {
        if(memo.containsKey(target)){
            return memo.get(target);
        }

        //If target is < 0, cant form any combination
        if(target < 0)
            return null;
        //If target == 0 , then the list can be formed
        if(target == 0)
            return new ArrayList<>();

        for(int num : nums){
            int remainder = target-num;
            List<Integer> result = howSum(nums, remainder, memo);
            if(result != null){
                List<Integer> newList = new ArrayList<>(result);
                //If the flow comes here, it means the number is required to form the target sum
                newList.add(num);
                memo.put(target,newList);
                return newList;
            }
        }
        memo.put(target,null);
        return null;
    }
}
