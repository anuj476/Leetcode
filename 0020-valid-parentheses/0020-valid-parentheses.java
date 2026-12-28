class Solution {
    public boolean isValid(String s) {
        char[] st = new char[s.length()];
        int top = 0;
        for (char c : s.toCharArray()) {
            if (c == '(') st[top++] = ')';
            else if (c == '{') st[top++] = '}';
            else if (c == '[') st[top++] = ']';
            else if (top == 0 || st[--top] != c) return false;
        }
        return top == 0;
    }
}