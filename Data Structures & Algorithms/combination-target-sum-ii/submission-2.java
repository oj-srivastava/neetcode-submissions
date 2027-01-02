class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Set<List<Integer>> result = new HashSet<>();
        List<Integer> list = new ArrayList<>();
        Arrays.sort(candidates);
        backtrack(candidates, target, 0, list, result);
        return new ArrayList<>(result);
    }

    public void backtrack(
        int[] candidates, int target, int i, List<Integer> list, Set<List<Integer>> result) {
        if (target == 0) {
            result.add(list);
        } else {
            if (i < candidates.length && candidates[i] <= target) {
                int tg = target - candidates[i];
                List<Integer> newList = new ArrayList<>(list);
                newList.add(candidates[i]);
                backtrack(candidates, tg, i + 1, newList, result);
            }
            if (i < candidates.length - 1) {
                int y = i;
                while(y<=candidates.length-1 && candidates[y]==candidates[i]){
                    y++;
                }
                if(y<candidates.length && candidates[y]!=candidates[i]){
                    backtrack(candidates, target, y, list, result);
                }
            }
        }
    }
}
