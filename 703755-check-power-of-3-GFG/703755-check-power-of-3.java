class Solution {
    static boolean isPowerOf3(int n) {
        // code here
        boolean isPower = true;
               while(n != 1){
                   if(n % 3 == 0){
                       n /= 3;
                       continue;
                   }
                   else{
                       isPower = false;
                       break;
                   }
               }

               return isPower;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna