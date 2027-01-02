class Solution {
    public int secondHighest(String s) {
        int num1 = -1; // largest digit
        int num2 = -1; // second-largest distinct digit

        for (char ch : s.toCharArray()) {
            if (ch >= '0' && ch <= '9') {
                int num = ch - '0';

                if (num > num1) {
                    num2 = num1;
                    num1 = num;
                } else if (num < num1 && num > num2) {
                    num2 = num;
                }
            }
        }

        return num2;
    }
}