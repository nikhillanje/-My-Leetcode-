// class Solution {
//     public int maxArea(int[] height) {

//         int maxWater = 0;

//         for(int i=0; i< height.length ; i++) {
//             for(int j=i+1 ; j< height.length ; j++) {

//                 int ht = Math.min(height[i] , height[j]);

//                 int width = j-i;

//                 int currWater = ht * width ;

//                 maxWater = Math.max(maxWater , currWater);

//             }
//         }

//         return maxWater ;
        
//     }
// }



class Solution {
    public int maxArea(int[] height) {
        int maxWater = 0;
        int left = 0;
        int right = height.length - 1;

        while (left < right) {
            int minHeight = Math.min(height[left], height[right]);
            int width = right - left;
            int currentWater = minHeight * width;
            maxWater = Math.max(maxWater, currentWater);

            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }

        return maxWater;
    }
}
