import java.util.HashMap;

public class DebugChallenge {
    public static char firstUniqueChar(String s) {
        HashMap<Character, Integer> map = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            map.put(c, map.getOrDefault(c, 1) + 1);
        }

        for (char c : map.keySet()) {
            if (map.get(c) == 1) {
                return c;
            }
        }

        return '-';
    }

    public static void main(String[] args) {
        System.out.println(firstUniqueChar("leetcode"));   // Expected: 'l'
        System.out.println(firstUniqueChar("loveleetcode")); // Expected: 'v'
        System.out.println(firstUniqueChar("aabb"));       // Expected: '-'
    }
}