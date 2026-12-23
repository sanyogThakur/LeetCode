class Solution{
    public int firstUniqChar(String s){

        Queue<Character> q = new LinkedList<>();
        HashMap<Character, Integer> map = new HashMap<>();

        for (int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);

            if (map.containsKey(ch)) {
                map.put(ch, map.get(ch) + 1);
            }else{
                q.add(ch);
                map.put(ch, 1);
            }
        }

        while (!q.isEmpty()) {
            char element = q.remove();

            if (map.get(element) == 1) {
                return s.indexOf(element);
            }
        }

        return -1;
    }
}
