class Solution {
    public int countGoodTriplets(int[] arr, int a, int b, int c) {
        int n = arr.length;
        int count = 0;
        int[] prefix = new int[1001];

        for (int j = 0; j < n; j++) {
            for (int k = j + 1; k < n; k++) {
                if (Math.abs(arr[j] - arr[k]) <= b) {
                    int low = Math.max(0, Math.max(arr[j] - a, arr[k] - c));
                    int high = Math.min(1000, Math.min(arr[j] + a, arr[k] + c));
                    if (low <= high) {
                        count += prefix[high] - (low == 0 ? 0 : prefix[low - 1]);
                    }
                }
            }
            for (int val = arr[j]; val <= 1000; val++) {
                prefix[val]++;
            }
        }

        return count;
    }
}