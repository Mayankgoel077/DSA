class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int n = nums.length;
        double sum = 0;
        for(int i = 0; i<k; i++){
            sum = sum + nums[i];
        }

        double avg = sum/k;
        double best = avg;

        for(int i =k; i<=n-1; i++){
            sum = sum - nums[i-k];
            sum = sum + nums[i];
            avg = sum/k;

            best = Math.max(best, avg);

        }

        return best;
    }
}