import java.util.Scanner;

class GFG {
    public static void main(String[] args) {
        // code here
        Scanner sc = new Scanner(System.in);
                if (sc.hasNextDouble()) {
                    double a = sc.nextDouble();
                    System.out.printf(Locale.US, "%.4e", a);
                }
                sc.close();
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna