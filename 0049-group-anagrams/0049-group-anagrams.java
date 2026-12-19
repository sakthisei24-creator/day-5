import java.util.*;

class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        HashMap<String, List<String>> map = new HashMap<>();

        for (String word : strs) {

            // Convert word into character array
            char[] ch = word.toCharArray();

            // Sort characters
            Arrays.sort(ch);

            // Use sorted word as key
            String key = new String(ch);

            // Add word to corresponding group
            map.putIfAbsent(key, new ArrayList<>());
            map.get(key).add(word);
        }

        return new ArrayList<>(map.values());
    }
}