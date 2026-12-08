class Solution {
    public int minimumAverageDifference(int[] nums) {

        int n = nums.length;
        long total = 0;
        long minDiff = Long.MAX_VALUE;

        for(int x : nums){

            total = total + x;
        
        }

        long ls = 0;
        int idx = -1;

        for(int i = 0 ; i < n ; i++){

            ls = ls + nums[i];
            long rs = total - ls;

            long leftAvg = ls / (i + 1);
            long rightAvg = i == n - 1 ? 0 : rs / (n - i - 1);

            long diff = Math.abs(leftAvg - rightAvg);

            if(diff < minDiff){

                minDiff = diff;
                idx = i;

            }

        } 

        return idx;

    }

}