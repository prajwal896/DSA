class Solution {
    public String longestCommonPrefix(String[] strs) {
        String s="";
        boolean hai=false;
        for(int i =0;i<strs[0].length();i++){
             hai=true;
        for(int j=0;j<strs.length;j++){
            if(i>= strs[j].length() || strs[0].charAt(i)!=strs[j].charAt(i)){
            hai=false;
            break;
            }
        }
          if(hai==true){
                s=s+strs[0].charAt(i);
            }
            else{
                break;
            }
        }
        return s;
    }
}