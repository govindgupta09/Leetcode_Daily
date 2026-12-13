class Solution {

    public String solve(String s) {
        List<String> specials = new ArrayList<>();

        int start = 0;
        int sum = 0;

        for (int i = 0; i < s.length(); i++) {

            sum += s.charAt(i) == '1' ? 1 : -1;

            if (sum == 0) {

                // Extract the inner substring
                String inner = s.substring(start + 1, i);

                // Recursively maximize the inner substring
                specials.add("1" + solve(inner) + "0");

                start = i + 1;
            }
        }

        // Sort in descending lexicographical order
        Collections.sort(specials, Collections.reverseOrder());

        // StringBuilder to concatenate results
        StringBuilder result = new StringBuilder();

        for (String str : specials) {
            result.append(str);
        }

        return result.toString();
    }

    public String makeLargestSpecial(String s) {
        return solve(s);
    }
}