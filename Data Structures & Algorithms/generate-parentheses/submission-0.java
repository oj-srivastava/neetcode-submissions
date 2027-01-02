class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>();
        String list = "";
        backtrack(n, 0, list, result);
        return result;
    }

    public void backtrack(int open, int close, String list, List<String> result) {
        if (open == 0 && close == 0){
            result.add(list);
        } else {
            if(open>0){
                String newString = "" + list + "(";
                backtrack(open-1, close+1, newString, result);
            }
            if(close>0){
                String newString = "" + list + ")";
                backtrack(open, close-1, newString, result);
            }
        }
    }
}
