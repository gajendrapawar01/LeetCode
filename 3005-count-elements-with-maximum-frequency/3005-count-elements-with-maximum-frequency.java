class Solution {
    public int maxFrequencyElements(int[] nums) {
        int[] freq = new int[101];
        int maxFreq = 0;
        int total = 0;

        for (int num : nums) {
            int count = ++freq[num];
            if (count > maxFreq) {
                maxFreq = count;
                total = count;
            } else if (count == maxFreq) {
                total += count;
            }
        }

        return total;
    }
}