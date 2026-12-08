
class Solution {
    public int maxSatisfied(int[] arr, int[] grumpy, int minutes) {

        int sum = 0;
        int unsatisfy = 0;

        for (int i = 0; i < arr.length; i++) {
            if (grumpy[i] == 0)
                sum += arr[i];
        }

        int i = 0;
        while (i < minutes) {
            if (grumpy[i] == 1)
                unsatisfy += arr[i];
            i++;
        }

        int max = unsatisfy;

        while (i < arr.length) {

            if (grumpy[i] == 1)
                unsatisfy += arr[i];

            if (grumpy[i - minutes] == 1)
                unsatisfy -= arr[i - minutes];

            max = Math.max(max, unsatisfy);
            i++;
        }

        return sum + max;
    }
}
