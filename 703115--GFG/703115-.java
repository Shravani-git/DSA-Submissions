class Solution {
    public static void modifyArray(int[] arr) {
        // code here
        int n = arr.length;
                HashSet<Integer> set = new HashSet<>();
                for (int x : arr) {
                    if (x != -1) {
                        set.add(x);
                    }
                }
                for (int i = 0; i < n; i++) {
                    if (set.contains(i)) {
                        arr[i] = i;
                    } else {
                        arr[i] = -1;
                    }
                }
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna