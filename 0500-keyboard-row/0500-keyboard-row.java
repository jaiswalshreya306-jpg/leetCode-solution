class Solution {
    public String[] findWords(String[] words) {
        String r1 = "qwertyuiop";
        String r2 = "asdfghjkl";
        String r3 = "zxcvbnm";

        List<String> ans = new ArrayList<>();

        for (String word : words) {
            String s = word.toLowerCase();

            String row = r1.indexOf(s.charAt(0)) != -1 ? r1 :
                         r2.indexOf(s.charAt(0)) != -1 ? r2 : r3;

            boolean valid = true;

            for (char ch : s.toCharArray()) {
                if (row.indexOf(ch) == -1) {
                    valid = false;
                    break;
                }
            }

            if (valid) {
                ans.add(word);
            }
        }

        return ans.toArray(new String[0]);
    }
}