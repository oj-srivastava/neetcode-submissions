class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Set<List<Integer>> result = new HashSet<>();
        List<Integer> list = new ArrayList<>();
        Arrays.sort(nums);
        backtrack(nums, list, 0, result);
        return new ArrayList<>(result);
    }

    public void backtrack(int[] nums, List<Integer> list, int i, Set<List<Integer>> result){
        if(i==nums.length){
            result.add(list);
        } else {
            int count = 0;
            int y = i;
            while(y<nums.length && nums[y]==nums[i]){
                count++;
                y++;
            }
            for(int j=0;j<count+1;j++){
                List<Integer> newList = new ArrayList<>(list);
                newList.addAll(Collections.nCopies(j, nums[i]));
                backtrack(nums, newList, y, result);
            }
        }
    }
}
