class Solution {
    public int maximizeSum(int[] arr, int k) {
        // code here
        int n = arr.length;
        Arrays.sort(arr);
               int i = 0;
               while (i < n && arr[i] < 0 && k > 0){
                       arr[i] = -arr[i];
                       i++;
                       k--;
               }
               Arrays.sort(arr);
               while (k > 0){
                   arr[0] = -arr[0];
                   k--;
               }
               long sum = 0;
               for(long num:arr){
                   sum += num;
               }
               return (int)sum;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna