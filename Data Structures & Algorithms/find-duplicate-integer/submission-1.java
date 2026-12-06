class Solution {
    public int findDuplicate(int[] nums) {
        Map<Integer, Integer> occurs = new HashMap<>();
        for(int i : nums){
            if(occurs.containsKey(i)){
                return i;
            } else {
                occurs.put(i, 1);
            }
        }
        return 0;
    }
}
