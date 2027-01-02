class Solution {
    public boolean exist(char[][] board, String word) {
        boolean result = false;
        Set<List<Integer>> visited = new HashSet<>();
        int rows = board.length;
        int cols = board[0].length;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (backtrack(i, j, board, visited, word, 0)) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean backtrack(int i, int j, char[][] board,
        Set<List<Integer>> visited, String word, int idx) {
            if(idx==word.length()){
                return true;
            }
            if (i < 0 || i >= board.length ||
                j < 0 || j >= board[0].length ||
                visited.contains(List.of(i, j)) ||
                board[i][j] != word.charAt(idx)) {
                return false;
            }
            visited.add(List.of(i, j));
            boolean found =
                backtrack(i + 1, j, board, visited, word, idx + 1) ||
                backtrack(i - 1, j, board, visited, word, idx + 1) ||
                backtrack(i, j + 1, board, visited, word, idx + 1) ||
                backtrack(i, j - 1, board, visited, word, idx + 1);
            visited.remove(List.of(i,j));
            return found;
        
    }
}
