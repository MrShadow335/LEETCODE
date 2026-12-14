class Solution {
    public int reverse(int n) {
        int rev = 0;

        if (n > 0) {
            while (n > 0) {

                // Check overflow before reversing
                if (rev > (Integer.MAX_VALUE - n % 10) / 10)
                    return 0;

                rev = (rev * 10) + (n % 10);
                n = n / 10;
            }
        }
        else {
            // Handle minimum integer value
            if (n == Integer.MIN_VALUE)
                return 0;

            n = -1 * n;

            while (n > 0) {

                // Check overflow before reversing
                if (rev > (Integer.MAX_VALUE - n % 10) / 10)
                    return 0;

                rev = (rev * 10) + (n % 10);
                n = n / 10;
            }

            return -1 * rev;
        }

        return rev;
    }
}