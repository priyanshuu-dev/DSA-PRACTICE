class Solution {
    public int[] simulateArray(int[] nums, int k) {
        int n = nums.length;
        for (int i =0 ; i<k;i+=1){
            int [] updated = nums.clone();
            for (int j =0 ; j<n ; j+=1){
                if(j>0 && nums[j]>nums[j-1]){
                    updated[j]+=1;

                }
                if(j<n-1 && nums[j] <= nums[j+1]){
                    updated[j]-=1;
                }
            }
            nums=updated;
        }
        
        return nums;
        
    }
}