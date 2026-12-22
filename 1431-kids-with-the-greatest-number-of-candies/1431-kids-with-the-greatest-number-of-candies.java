class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        int maxcandie = candies[0];
        for(int i = 0; i < candies.length; i++) {
            if(candies[i] > maxcandie) {
                maxcandie = candies[i];
            }
        }
       List<Boolean> result = new ArrayList<>();
       for(int i = 0; i < candies.length; i++) {
            if(candies[i] + extraCandies >= maxcandie) {
                result.add(true);
            }
            else {
                result.add(false);
            }
        }

        return result;
    }
}
