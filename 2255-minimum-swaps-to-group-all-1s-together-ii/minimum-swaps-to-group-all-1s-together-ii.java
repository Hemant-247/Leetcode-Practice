class Solution {
    public int minSwaps(int[] nums) {
        int n = nums.length;
        int ones = 0;

        for (int i = 0; i < n; i++) {
            if (nums[i] == 1) {
                ones++;
            }
        }
        if(ones==0) return 0;
        int[] arr = new int[2 * n];

        for (int i = 0; i < n; i++) {
            arr[i] = nums[i];
            arr[i + n] = nums[i];
        }
        int i = 0, j = 0;
        int count = 0;
        int ans = Integer.MAX_VALUE;
        while (j <arr.length) {
            if (arr[j] == 1) {
                count++;
            }
            if (j - i + 1 == ones) {
                ans = Math.min(ans, ones - count);
                if (arr[i] == 1) {
                    count--;
                }
                i++;
            }
            j++;
        }
        return ans;
    }
}