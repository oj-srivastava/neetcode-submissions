class Solution {
    public int findDuplicate(int[] nums) {
        int fast=0, slow=0;
        int n = nums.length;
        while(true){
            fast=nums[nums[fast]];
            slow=nums[slow];
            if(fast==slow){
                break;
            }
        }
        slow=0;
        while (fast != slow) {
            fast = nums[fast];
            slow = nums[slow];
        }
        return slow;
    }
}
