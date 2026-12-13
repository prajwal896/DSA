class Solution {
    public boolean wordPattern(String pattern, String s) {

        String[] words = s.split(" ");

        if(pattern.length() != words.length){
            return false;
        }

        HashMap<Character, String> st = new HashMap<>();
        HashMap<String, Character> ts = new HashMap<>();

        for(int i = 0; i < pattern.length(); i++){

            char a = pattern.charAt(i);
            String b = words[i];

            if(st.containsKey(a) && !st.get(a).equals(b)){
                return false;
            }

            if(ts.containsKey(b) && ts.get(b) != a){
                return false;
            }

            st.put(a, b);
            ts.put(b, a);
        }

        return true;
    }
}