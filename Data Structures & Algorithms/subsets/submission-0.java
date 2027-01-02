class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        backtrack(nums, list, 0, result);
        return result;
    }

    public void backtrack(int[] nums, List<Integer> list, int i, List<List<Integer>> result){
        if(i==nums.length){
            result.add(list);
        } else {
            List<Integer> include = new ArrayList<>(list);
            List<Integer> exclude = new ArrayList<>(list);
            include.add(nums[i]);
            backtrack(nums, include, i+1, result);
            backtrack(nums, exclude, i+1, result);
        }
        
    }
}
