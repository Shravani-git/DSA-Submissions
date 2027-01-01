class Solution {
    public double findArea(int a, int b, int c) {
        // code here
        if (a + b <= c || a + c <= b || b + c <= a) {
                   return 0.0;
               }
        double s = (a + b + c) / 2.0;

                double area = Math.sqrt(s * (s - a) * (s - b) * (s - c));

                 return Math.floor(area * 1000.0) / 1000.0;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna