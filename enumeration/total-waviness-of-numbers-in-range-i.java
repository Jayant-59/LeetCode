
class Solution {
    public int totalWaviness(int num1, int num2) {
        int total = 0;
        for (int num = num1; num <= num2; num++) {
            total += waviness(num);
        }
        return total;
    }

    public int waviness(int num) {
        int[] digits = new int[6];
        int count = 0;

        while (num > 0) {
            digits[count++] = num % 10;
            num /= 10;
        }

        int wave = 0;

        for (int i = 1; i < count - 1; i++) {
            if ((digits[i] > digits[i - 1] &&
                 digits[i] > digits[i + 1]) ||
                (digits[i] < digits[i - 1] &&
                 digits[i] < digits[i + 1])) {

                wave++;
            }
        }
        return wave;
    }
}
