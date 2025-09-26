package dp.memoization;

import java.util.HashMap;

public class CanSum {
    public static void main(String[] args) {
        int nums[] = new int[] {7,14};
        int target = 300;
        boolean res=canSum(nums,target,new HashMap<>());
        System.out.println(" can sum ? "+res);
        
    }

    private static boolean canSum(int nums[], int target,HashMap<Integer,Boolean> memo ) {
        if(memo.containsKey(target)){
            return memo.get(target);
        }

        if(target < 0)
            return false;
        if(target == 0)
            return true;

        for(int num : nums){
            int remainder = target-num;
            if(canSum(nums,remainder,memo)){
                memo.put(target,true);
                return true;
            }
        }
        memo.put(target,true);
        return false;
    }
}
