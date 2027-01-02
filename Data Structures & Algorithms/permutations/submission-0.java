class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        backtrack(nums, 0, list, result);
        return result;
    }

    public void backtrack(int[] nums, int i, List<Integer> list, List<List<Integer>> result){
        if(i==nums.length){
            result.add(list);
        } else {
            for(int j = 0;j<nums.length;j++){
                int n = nums[j];
                if(!list.contains(n)){
                    List<Integer> newList = new ArrayList<>(list);
                    newList.add(n);
                    backtrack(nums, i+1, newList, result);
                }
            }
        }
    }
}
