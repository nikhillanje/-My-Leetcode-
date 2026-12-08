class Solution {
    public int minimumAverageDifference(int[] nums) {

        int n = nums.length;

        long sum = 0;
        for(int ele : nums){
            sum+=ele;
        }

        long ele1 = 0;
        long avg = Long.MAX_VALUE;
        int idx = 0;

        for(int i = 0 ; i < n ; i++){

            ele1 = ele1 + nums[i];
            long n1 = ele1 / (i + 1);

            long ele2 = sum - ele1;
            long n2 = (i == n - 1) ? 0 : ele2 / (n - i - 1);

            long curr_avg = Math.abs(n1-n2);

            if(curr_avg < avg){
                avg = curr_avg;
                idx = i;
            }
        }

        return idx;

    }
}