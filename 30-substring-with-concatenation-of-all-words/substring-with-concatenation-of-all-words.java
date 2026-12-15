class Solution {
    public List<Integer> findSubstring(String s, String[] words) {
        List<Integer> ans = new ArrayList<>();

        int n = s.length();
        int len = words[0].length();
        int total = words.length;

        Map<String, Integer> map = new HashMap<>();

        for (String w : words)
            map.put(w, map.getOrDefault(w, 0) + 1);

        for (int i = 0; i < len; i++) {
            int left = i, count = 0;
            Map<String, Integer> seen = new HashMap<>();

            for (int j = i; j + len <= n; j += len) {
                String word = s.substring(j, j + len);

                if (!map.containsKey(word)) {
                    seen.clear();
                    count = 0;
                    left = j + len;
                } else {
                    seen.put(word, seen.getOrDefault(word, 0) + 1);
                    count++;

                    while (seen.get(word) > map.get(word)) {
                        String first = s.substring(left, left + len);
                        seen.put(first, seen.get(first) - 1);
                        left += len;
                        count--;
                    }

                    if (count == total) {
                        ans.add(left);

                        String first = s.substring(left, left + len);
                        seen.put(first, seen.get(first) - 1);
                        left += len;
                        count--;
                    }
                }
            }
        }

        return ans;
    }
}
