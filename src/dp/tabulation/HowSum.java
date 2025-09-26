// How Sum
//
//        Problem:
//        Given a target sum and an array of numbers, return any one combination of numbers that add up exactly to the target sum.
//
//        If there are multiple possible combinations, return any one.
//
//        If not possible, return null.
//
//        Example:
//
//        howSum(7, [5,3,4,7]) → [4,3]   (or [7])
//        howSum(7, [2,4]) → null

package dp.tabulation;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class HowSum {

    public static void main(String[] args) {
        int nums[] = new int[] {5,3,4};
        int target = 6;

        // dp[i] stores a combination (list) that adds up to i
        List<List<Integer>> resAry = new ArrayList<>(Collections.nCopies(target + 1, null));
        // base case: sum 0 → empty list
        resAry.set(0, new ArrayList<>()); // base case: sum 0 → empty list

        List<Integer> res= howSum(nums,target,resAry);

        res.stream().forEach(n -> {
            System.out.println("   "+n);
        });

    }


    private static List<Integer> howSum(int[] nums, int target, List<List<Integer>> resAry) {



        for (int i = 0; i <= target; i++) {
            // only proceed if current sum is achievable
            if (resAry.get(i) != null) {
                for (int num : nums) {
                    int next = i + num;
                    if(next <= target){
                        List<Integer> resOfCombiantion = new ArrayList<>(resAry.get(i));
                        resOfCombiantion.add(num);

                        // assign only if dp[next] is not yet filled
                        if (resAry.get(next) == null) {
                            resAry.set(next, resOfCombiantion);
                        }
                    }
                }
            }
        }

        return resAry.get(target);
    }
}
