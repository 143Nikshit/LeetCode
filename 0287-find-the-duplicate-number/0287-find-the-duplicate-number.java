class Solution {
    public int findDuplicate(int[] nums) {
        // for(int i = 0; i < nums.length; i++)
        // {
        //     for(int j = i + 1; j < nums.length; j++)
        //     {
        //         if(nums[i] == nums[j])
        //         {
        //             return nums[i]; // Return the duplicate immediately
        //         }
        //     }
        // }
        // return -1;


        int ans=0;
        for(int i=0; i<nums.length; i++){
            int ele = nums[i];
            ele = Math.abs(ele);

            if(nums[ele]>0){
                nums[ele] = -nums[ele];
            }else{
                ans=ele;
                break;
            }
        }
        for(int i=0; i<nums.length; i++){
            nums[i]=Math.abs(nums[i]);
        }
        return ans;
    }
}