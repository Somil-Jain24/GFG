import java.util.*;

class Solution {
    public int longestEqualK(int[] arr, int k) {
        int n = arr.length;
        int left = 0;
        int ans = 0;

        Deque<Integer> dq = new ArrayDeque<>();
        long sum = 0;

        for (int right = 0; right < n; right++) {
            sum += arr[right];

            while (!dq.isEmpty() && arr[dq.peekLast()] < arr[right]) {
                dq.pollLast();
            }

            dq.offerLast(right);

            while (left <= right) {
                long max = arr[dq.peekFirst()];
                long cost = max * (right - left + 1L) - sum;

                if (cost <= k) break;

                if (dq.peekFirst() == left) {
                    dq.pollFirst();
                }

                sum -= arr[left];
                left++;
            }

            ans = Math.max(ans, right - left + 1);
        }

        return ans;
    }
}