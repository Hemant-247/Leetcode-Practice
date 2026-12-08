
class Solution {

    public int countVowelSubstrings(String word) {

        int ans = 0;

        for (int i = 0; i < word.length(); i++) {

            HashMap<Character, Integer> map = new HashMap<>();

            for (int j = i; j < word.length(); j++) {

                char ch = word.charAt(j);

                if (ch != 'a' && ch != 'e' && ch != 'i' &&
                    ch != 'o' && ch != 'u') {
                    break;
                }

                map.put(ch, map.getOrDefault(ch, 0) + 1);

                if (map.size() == 5) {
                    ans++;
                }
            }
        }

        return ans;
    }
}
