#include <stdio.h>

int main() {
    int a;
    scanf("%d", &a);
    float b;
    scanf("%f", &b);
    double c;
    scanf("%lf", &c);
    long d;
    scanf("%ld", &d);

    // print the size of a, b, c, d using sizeof() operator
    // Print the size of a, b, c, d
      printf("%zu %zu %zu %zu",
             sizeof(a), sizeof(b), sizeof(c), sizeof(d));

    return 0;
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna