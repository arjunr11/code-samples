//Best Sum
//
//        Problem:
//        Given a target sum and an array of numbers, return the shortest combination of numbers that add up exactly to the target sum.
//
//        If there are multiple shortest combinations, return any one.
//
//        If not possible, return null.
//
//        Example:
//
//        bestSum(7, [5,3,4,7]) → [7]     (shortest)
//        bestSum(8, [2,3,5]) → [3,5]

package dp.tabulation;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BestSum {

    public static void main(String[] args) {
        int nums[] = new int[] {5,3,7};
        int target = 7;

        // dp[i] stores a combination (list) that adds up to i
        List<List<Integer>> resAry = new ArrayList<>(Collections.nCopies(target + 1, null));
        // base case: sum 0 → empty list
        resAry.set(0, new ArrayList<>()); // base case: sum 0 → empty list

        List<Integer> res= bestSum(nums,target,resAry);

        res.stream().forEach(n -> {
            System.out.println("   "+n);
        });

    }


    private static List<Integer> bestSum(int[] nums, int target, List<List<Integer>> dp) {

        List<Integer> bestSumCombination = null;

        for (int i = 0; i <= target; i++) {
            // only proceed if current sum is achievable
            if (dp.get(i) != null) {
                for (int num : nums) {
                    int next = i + num;
                    if(next <= target){
                        List<Integer> resOfCombiantion = new ArrayList<>(dp.get(i));
                        resOfCombiantion.add(num);

                        // assign only if dp[next] is not yet filled
                        if (dp.get(next) == null || resOfCombiantion.size() < dp.get(next).size()) {
                            dp.set(next, resOfCombiantion);

                        }
                    }
                }
            }
        }

        return dp.get(target);
    }
}
