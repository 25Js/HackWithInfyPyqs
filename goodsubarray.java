import java.util.*;

class Solution {

    public static long maxGoodSubarraySum(int[] A, int N, int k) {

        Map<Integer, Integer> freq = new HashMap<>();

        int left = 0;
        long sum = 0;
        long maxSum = 0;

        for (int right = 0; right < N; right++) {

            // Add current element
            sum += A[right];
            freq.put(A[right], freq.getOrDefault(A[right], 0) + 1);

            // Shrink window if distinct > k
            while (freq.size() > k) {

                int val = A[left];
                sum -= val;

                freq.put(val, freq.get(val) - 1);

                if (freq.get(val) == 0) {
                    freq.remove(val);
                }

                left++;
            }

            // Update answer
            maxSum = Math.max(maxSum, sum);
        }

        return maxSum;
    }
}

