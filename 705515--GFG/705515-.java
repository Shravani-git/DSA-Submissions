class Solution {
    public int firstDigit(int n) {
        // code here
        int last = 0;

           while (n > 0){
               last = n %10;
               n = n /10;
           }
           return last;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna