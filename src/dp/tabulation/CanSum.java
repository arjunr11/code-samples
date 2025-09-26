//Problem:
//Given a target sum and an array of numbers, determine if it is possible to generate the target sum using numbers from the array.
//
//You may use each number unlimited times.
//
//Return a boolean (true/false).
//
//Example:package dp.tabulation;

public class CanSum {
    public static void main(String[] args) {
        int nums[] = new int[] {5,3,4};
        int target = 7;

        boolean resAry[] = new boolean[target+1];
        resAry[0] = true;

        boolean result = canSum(nums,target,resAry);
        System.out.println(" can sum ? "+result);
        }

    private static boolean canSum(int nums[], int target, boolean resAry[]) {

        for (int i = 1; i <= target; i++) {
            if (resAry[i]) {
                for (int num : nums) {
                    if(i+num <= target){
                        resAry[i + num] = true;
                    }
                }
            }
        }

        return resAry[target];
    }
}



