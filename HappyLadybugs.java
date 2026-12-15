class Result {

    public static String happyLadybugs(String b) {

        HashMap<Character, Integer> map = new HashMap<>();
        
        boolean empty = false;

        for (char ch : b.toCharArray()) {

            if (ch == '_') {
                empty = true;
            } else {
                if (map.containsKey(ch)) {
                    map.put(ch, map.get(ch) + 1);
                } else {
                    map.put(ch, 1);
                }
            }
        }

    
        if (empty) {

            for (int count : map.values()) {
                if (count == 1) {
                    return "NO";
                }
            }

            return "YES";
        }

      
        for (int left = 0; left < b.length(); left++) {

            boolean happy = false;

            if (left > 0 && b.charAt(left) == b.charAt(left - 1)) {
                happy = true;
            }

            if (left < b.length() - 1 &&
                b.charAt(left) == b.charAt(left + 1)) {
                happy = true;
            }

            if (!happy) {
                return "NO";
            }
        }

        return "YES";
    }
}
