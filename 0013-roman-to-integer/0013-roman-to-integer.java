class Solution {
    public int romanToInt(String s) {
HashMap<Character, Integer> map = new HashMap<>();
map.put('I', 1);
map.put('V', 5);
map.put('X', 10);
map.put('L', 50);
map.put('C', 100);
map.put('D', 500);
map.put('M', 1000);
int total=0;
for(int k=0;k<s.length();k++){
    if(map.containsKey(s.charAt(k))){
        if(k==s.length()-1){
            total=total+map.get(s.charAt(k));
            return total;
        }
        else{
        if(s.charAt(k)=='I' && (s.charAt(k+1)=='V' || s.charAt(k+1)=='X')){
            total=total+(map.get(s.charAt(k+1))-map.get('I'));
            k=k+1;
        }
        else if(s.charAt(k)=='X' && (s.charAt(k+1)=='C' || s.charAt(k+1)=='L')){
            total=total+(map.get(s.charAt(k+1))-map.get('X'));
            k=k+1;
        }
        else if(s.charAt(k)=='C' && (s.charAt(k+1)=='D' || s.charAt(k+1)=='M')){
            total=total+(map.get(s.charAt(k+1))-map.get('C'));
            k=k+1;
        }
        else{
         total=total+map.get(s.charAt(k));
        }}
    }
    
}
return total;
    

    }
}