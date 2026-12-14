class Solution {
    private List<List<Integer>> result = new ArrayList<>();
    private List<Integer> currentCombination = new ArrayList<>();
    private int[] candidates;

    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        this.candidates = candidates;

        backtrack(0, target);

        return result;
    }

    private void backtrack(int startIndex, int remainingSum) {
        if (remainingSum == 0) {
            result.add(new ArrayList<>(currentCombination));
            return;
        }

        if (startIndex >= candidates.length || remainingSum < candidates[startIndex]) {
            return;
        }

        for (int index = startIndex; index < candidates.length; index++) {
            if (index > startIndex && candidates[index] == candidates[index - 1]) {
                continue;
            }

            currentCombination.add(candidates[index]);

            backtrack(index + 1, remainingSum - candidates[index]);

            currentCombination.remove(currentCombination.size() - 1);
        }
    }
}