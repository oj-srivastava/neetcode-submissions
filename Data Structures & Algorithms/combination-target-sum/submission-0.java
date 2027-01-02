class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        backtrack(0, nums, target, list, result);
        return result;
    }

    public void backtrack(int i, int[] nums, int target, List<Integer> list, List<List<Integer>> result){
        if(target==0){
            result.add(list);
        } else {
            if(nums[i] <= target){
                int tg = target - nums[i];
                List<Integer> newList = new ArrayList<>(list);
                newList.add(nums[i]);
                backtrack(i, nums, tg, newList, result);
            }
            if(i<nums.length-1){
                backtrack(i+1, nums, target, list, result);
            }
        }
    }
}
