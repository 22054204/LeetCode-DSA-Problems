class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        Map<Character, HashSet<Character>> map = new HashMap<>();

        for(int i = 0; i < mappings.length; i++){
            char old = mappings[i][0];
            char replacement = mappings[i][1];

            if(!map.containsKey(old)){
                map.put(old, new HashSet<>());
            }

            map.get(old).add(replacement);
        }

        int n = s.length();
        int m = sub.length();

        for(int i = 0; i <= n - m; i++){
            int j = 0;

            for(; j < m; j++){
                char a = sub.charAt(j);
                char b = s.charAt(i + j);

                if(a == b) continue;

                if(map.containsKey(a) && map.get(a).contains(b)){
                    continue;
                }

                break;
            }

            if(j == m) return true;
        }

        return false;
    }
}