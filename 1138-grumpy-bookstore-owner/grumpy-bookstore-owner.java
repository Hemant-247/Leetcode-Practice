
class Solution {
    public int maxSatisfied(int[] arr, int[] grumpy, int minutes) {

        int sum = 0;
        for (int i = 0; i <arr.length; i++) {
            if (grumpy[i] == 0)
                sum += arr[i];
        }

        int i = 0, j = 0;
        int unsatisfy = 0, max = 0;

        while (j < arr.length) {

            if (grumpy[j] == 1)
                unsatisfy += arr[j];

            if (j - i + 1 > minutes) {
                if (grumpy[i] == 1)
                    unsatisfy -= arr[i];
                i++;
            }

            max = Math.max(max, unsatisfy);
            j++;
        }

        return sum + max;
    }
}
