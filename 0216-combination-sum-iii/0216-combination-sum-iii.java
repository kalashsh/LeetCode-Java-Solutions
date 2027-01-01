class Solution {
    List<List<Integer>> res = new ArrayList<>();
    public List<List<Integer>> combinationSum3(int k, int n) {
        genCombinations(k, n, 1, new ArrayList<>(), 0);
        return res;
    }
    public void genCombinations(int k, int target, int start, List<Integer> current, int sum) {
        if (current.size() == k) {
            if (sum == target) res.add(new ArrayList<>(current));
            return;
        }
        for (int i = start; i <= 9; i++) {
            if (sum + i > target) break;
            current.add(i);
            genCombinations(k, target, i + 1, current, sum + i);
            current.remove(current.size() - 1);
        }
    }
}