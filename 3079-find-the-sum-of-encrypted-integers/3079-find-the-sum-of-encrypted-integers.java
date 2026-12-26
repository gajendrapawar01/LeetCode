class Solution {
    public int sumOfEncryptedInt(int[] nums) {
        int sum = 0;

        for (int num : nums) {
            int maxDigit = 0;
            int multiplier = 0;

            while (num > 0) {
                int digit = num % 10;
                if (digit > maxDigit) {
                    maxDigit = digit;
                }
                multiplier = multiplier * 10 + 1;
                num /= 10;
            }

            sum += maxDigit * multiplier;
        }

        return sum;
    }
}