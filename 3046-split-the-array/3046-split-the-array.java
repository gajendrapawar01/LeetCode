class Solution {
    public boolean isPossibleToSplit(int[] nums) {
        int[] freq = new int[101];

        for (int num : nums) {
            if (++freq[num] > 2) {
                return false;
            }
        }

        return true;
    }
}