class Solution {
    public int findDuplicate(int[] nums) {
         int l=1,h=nums.length-1;

        while(l<h){
            int mid=l+(h-l)/2;
            int count=0;

            for(int i=0;i<nums.length;i++){
                if(nums[i]<=mid){
                    count++;
                }
            }

            if(count>mid){
                h=mid;
            }
            else{
                l=mid+1;
            }
        }

        return l;
    }
}