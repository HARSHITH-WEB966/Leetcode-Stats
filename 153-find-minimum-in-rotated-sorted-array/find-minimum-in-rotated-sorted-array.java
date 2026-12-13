class Solution {
    public int findMin(int[] nums) {

int l=0,h=nums.length-1;
int ans=Integer.MAX_VALUE;

while(l<=h){
    int mid=(l+h)/2;
    if(nums[l]<=nums[mid]){
        ans=Math.min(ans,nums[l]);
        l=mid+1;
    }
    else
    {
        ans=Math.min(ans,nums[mid]);
        h=mid-1;
    }
}
return ans;

        // int min=Integer.MAX_VALUE;
        // for(int i=0;i<nums.length;i++){
        //     if(nums[i]<min) min=nums[i];
        // }
        // return min;
    }
}