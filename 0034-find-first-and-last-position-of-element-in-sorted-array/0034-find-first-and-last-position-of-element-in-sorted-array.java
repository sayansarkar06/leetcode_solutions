class Solution {
    public int[] searchRange(int[] nums, int target) {
        int o[] = new int[2];
        int low=0;
        int high=nums.length-1;
        o[0]=-1;
        while (low<=high)
        {
            int mid=(low+high)/2;
            if(nums[mid]>target)
            high=mid-1;
            else if (nums[mid]<target)
            low=mid+1;
            else 
            {
                high=mid-1;
                o[0]=mid;
            }
        }
        o[1]=-1;
        low=0;
        high=nums.length-1;
        while (low<=high)
        {
            int mid=(low+high)/2;
            if(nums[mid]>target)
            high=mid-1;
            else if (nums[mid]<target)
            low=mid+1;
            else 
            {
                low=mid+1;
                o[1]=mid;
            }
        }
        return o;
    }
}