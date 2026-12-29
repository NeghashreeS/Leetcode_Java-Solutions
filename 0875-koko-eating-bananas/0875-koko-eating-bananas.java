class Solution {
    public int minEatingSpeed(int[] piles, int h) {

        int left = 1;
        int right = 0;

        for (int i = 0; i < piles.length; i++) {
            right = Math.max(right, piles[i]);
        }
         while (left < right) {
            int mid = left + (right - left) / 2;
            long totalHours = 0;
            for (int i = 0; i < piles.length; i++) {
                totalHours =totalHours+ (piles[i] + (long) mid - 1) / mid;
            }
            if (totalHours <= h) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }

        return left;
    }
}