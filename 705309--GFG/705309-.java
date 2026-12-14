class Solution {
    boolean isSquare(int points[][]) {
        // code here
        
        int a = Math.abs(points[0][0] - points[0][1]);
        int b = Math.abs(points[1][0] - points[1][1]);
        int c = Math.abs(points[2][0] - points[2][1]);
        int d = Math.abs(points[3][0] - points[3][1]);

        if(a==0 && a==b && b==c && c==d && d==a){
            return false;
        }

        if (a+c == b+d){
            return true;
        }
        return false;
    }
};

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna