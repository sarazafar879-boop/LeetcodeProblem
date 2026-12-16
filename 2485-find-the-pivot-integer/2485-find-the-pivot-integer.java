
class Solution {
    public int pivotInteger(int n) {

        int[] leftSum = new int[n +2];
        int[] rightSum = new int[n +2];

        // Calculate left sum
        for (int i = 1; i <=n; i++) {
            leftSum[i] = leftSum[i - 1] + i;
        }

        // Calculate right sum
        for (int i = n; i >= 1; i--) {
            rightSum[i] = rightSum[i + 1] + i;
        }

        // Find pivot integer
        for (int i = 1; i <= n; i++) {
            if (leftSum[i] == rightSum[i]) {
                return i;
            }
        }

        return -1;
    }
}
