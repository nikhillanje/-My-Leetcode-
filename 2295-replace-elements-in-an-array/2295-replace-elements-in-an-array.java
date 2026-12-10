class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {

        // int m = operations.length;
        // int i = 0;

        // while(m > 0){

        //     int ele = nums[i];

        //     for(int j = 0 ; j < operations.length ; j++){

        //         if(ele == operations[j][0]){
        //             nums[i] = operations[j][1];
        //             m--;
        //         }
        //     }

        //     if(i == nums.length - 1){
        //         i = -1;
        //     }

        //     i++;
        
        // }

        // return nums;



        // for(int j = 0; j < operations.length; j++){

        //     int ele = operations[j][0];

        //     for(int i = 0; i < nums.length; i++){

        //         if(nums[i] == ele){
        //             nums[i] = operations[j][1];
        //             break;
        //         }
        //     }
        // }

        // return nums;


        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }

        for (int j = 0; j < operations.length; j++) {

            int oldVal = operations[j][0];
            int newVal = operations[j][1];

            int idx = map.get(oldVal);

            nums[idx] = newVal;

            map.remove(oldVal);
            map.put(newVal, idx);
        }

        return nums;
        
    }
}