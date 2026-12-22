class Solution {
    public int removeElement(int[] nums, int val) {
        int j=0;
        int i=0;
        while( i<nums.length){
            if(nums[i]!=val){
                int temp=nums[i];
                nums[i]=nums[j];
                nums[j]=temp;
                j++;
            }
i++;
        }
        return j;
    }
}