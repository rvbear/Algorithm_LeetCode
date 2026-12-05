class Solution {
    private static final String[] NEAR = new String[128];

    static {
        for (int i = 0; i < 26; i++) {
            NEAR['a' + i] = "" + (char) ('a' + (i + 25) % 26) + (char) ('a' + (i + 1) % 26);
        }
    }

    public String resultingString(String s) {
        StringBuilder stb = new StringBuilder(" ");

        for (char c : s.toCharArray()) {
            if (NEAR[c].indexOf(stb.charAt(stb.length() - 1)) >= 0) {
                stb.setLength(stb.length() - 1);
            } else {
                stb.append(c);
            }
        }

        return stb.substring(1);
    }
}
