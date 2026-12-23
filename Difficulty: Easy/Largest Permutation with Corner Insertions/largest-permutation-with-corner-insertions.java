class Solution {
    public ArrayList<Integer> largestPermutation(int[] arr) {

        Deque<Integer> deque = new ArrayDeque<>();
        int max = Integer.MIN_VALUE;

        for (int num : arr) {

            if (num >= max) {
                deque.offerFirst(num);
                max = num;
            } else {
                deque.offerLast(num);
            }
        }

        return new ArrayList<>(deque);
    }
}