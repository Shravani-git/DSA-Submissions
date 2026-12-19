class Solution {
    public String twosComplement(String s) {
        // code here
        char [] ch=s.toCharArray();
        int carry=1;
                for (int i = ch.length - 1; i >= 0; i--) {

                            if (carry == 1) {
                                if (ch[i] == '1') {
                                    carry = 0;
                                }
                            }
                            else {
                                if (ch[i] == '1') {
                                    ch[i] = '0';
                                }
                                else {
                                    ch[i] = '1';
                                }
                            }
                        }
                 return new String(ch);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna