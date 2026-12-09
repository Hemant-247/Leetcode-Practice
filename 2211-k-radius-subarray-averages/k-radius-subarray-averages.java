class Solution {
    public int[] getAverages(int[] nums, int k) {
        int n = nums.length;
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) arr[i] = -1;
        int size = 2 * k + 1;
        int left = 0, right = 0;
        long sum = 0;
        while (right < n) {
            sum += nums[right];
            if (right - left + 1 == size) {
                arr[left + k] = (int)(sum / size);
                sum -= nums[left];
                left++;
            }
            right++;
        }
        return arr;
    }
}