import java.util.*;
class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        Map<Character, Set<Character>> map = new HashMap<>();
        for (char[] m : mappings) {
            map.computeIfAbsent(m[0], x -> new HashSet<>()).add(m[1]);
        }
        for (int i = 0; i <= s.length() - sub.length(); i++) {
            boolean valid = true;
            for (int j = 0; j < sub.length(); j++) {
                char a = sub.charAt(j);
                char b = s.charAt(i + j);
                if (a != b && !map.getOrDefault(a, Collections.emptySet()).contains(b)) {
                    valid = false;
                    break;
                }
            }
            if (valid) return true;
        }
        return false;
    }
}