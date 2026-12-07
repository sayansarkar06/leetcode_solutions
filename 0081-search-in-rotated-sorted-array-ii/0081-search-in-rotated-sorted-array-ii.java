class Solution {
    public boolean search(int[] nums, int target) {
        int flag=0;
        for (int ele:nums)
        {
            if(ele==target)
            {
            flag=1;
            break;
            }
        }
        if(flag==1)
        return true;
        else 
        return false;
    }
}