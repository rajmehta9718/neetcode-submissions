class Solution {
    static Map<Integer, List<String>> map = new HashMap<>();

    static {
        map.put(2, List.of("a", "b", "c"));
        map.put(3, List.of("d", "e", "f"));
        map.put(4, List.of("g", "h", "i"));
        map.put(5, List.of("j", "k", "l"));
        map.put(6, List.of("m", "n", "o"));
        map.put(7, List.of("p", "q", "r", "s"));
        map.put(8, List.of("t", "u", "v"));
        map.put(9, List.of("w", "x", "y", "z"));
    }

    public List<String> letterCombinations(String digits) {
        if(digits == null || digits.length() == 0)
            return Collections.emptyList();
        List<String> res = new ArrayList<>();
        solve(0, new StringBuilder(), res, digits.toCharArray());
        return res;
    }

    public void solve(int idx, StringBuilder sb, List<String> res, char[] digits) {
        if (idx == digits.length) {
            res.add(sb.toString());
            return;
        }

        for (int i = 0; i < map.get(digits[idx] - '0').size(); i++) {
            sb.append(map.get(digits[idx] - '0').get(i));
            solve(idx + 1, sb, res, digits);
            sb.deleteCharAt(sb.length() - 1);
        }
    }
}