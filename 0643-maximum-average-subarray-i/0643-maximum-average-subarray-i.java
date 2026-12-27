class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int sum = 0;
        for(int i = 0 ; i < k ; i++){  // phle sb add
            sum += nums[i];            //phle sb add
        }
        int max = sum;                 //phla sum hi best mana
        for(int i = k ; i < nums.length ; i++){
            sum += nums[i];           //new add
            sum -= nums[i - k];       //old subtract , old remove
            max = Math.max(max,sum);
        }
        return (double) max / k;
    }
}