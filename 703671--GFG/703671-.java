class Solution {
    public int gcd(int arr[]) {
        // code here
        int n=arr.length;
        int gcd=arr[0];
              for(int i=0;i<n-1;i++){
                  gcd=gcd(gcd,arr[i+1]);
              }

              return gcd;

          }
          static int gcd(int a,int b){
              if(b==0)
              return a;
              return gcd(b,a%b);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna