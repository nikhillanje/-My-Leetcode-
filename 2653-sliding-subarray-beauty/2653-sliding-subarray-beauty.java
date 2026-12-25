class Solution {
    public int[] getSubarrayBeauty(int[] nums, int k, int x) {
        
        int n = nums.length;
        int[] ans = new int[n - k + 1];
        int[] freq = new int[51];

        int index = 0;

        for (int i = 0; i < n; i++) {

            // Add current element if negative
            if (nums[i] < 0) {
                freq[-nums[i]]++;
            }

            // Remove element outside the window
            if (i >= k && nums[i - k] < 0) {
                freq[-nums[i - k]]--;
            }

            // Process complete window
            if (i >= k - 1) {

                int count = 0;
                ans[index] = 0;

                for (int j = 50; j >= 1; j--) {

                    count += freq[j];

                    if (count >= x) {
                        ans[index] = -j;
                        break;
                    }
                }

                index++;
            }
        }

        return ans;

        
    }
}