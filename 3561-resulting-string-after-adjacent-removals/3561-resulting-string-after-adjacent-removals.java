
class Solution {
    public String resultingString(String s) {

        StringBuilder stack = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            int n = stack.length();

            if (n > 0) {

                char last = stack.charAt(n - 1);

                // Check consecutive characters, including a and z
                if (Math.abs(ch - last) == 1 ||
                    Math.abs(ch - last) == 25) {

                    stack.deleteCharAt(n - 1);
                    continue;
                }
            }

            stack.append(ch);
        }

        return stack.toString();
    }
}