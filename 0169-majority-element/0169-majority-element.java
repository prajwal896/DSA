class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer, Integer> count= new HashMap<>();
        int i=0;
        
        while(i<nums.length){
            int C=0;
            if(count.containsKey(nums[i])){
                int m= count.get(nums[i]);
               count.replace(nums[i], m+1);
            }
            else{
                C++;
                count.put(nums[i], C);
            }
            i++;
        }
        int ans =0;
        int max=0;
        for (int key : count.keySet()) {
     int val=count.get(key);
     if(val>max){
        max=val;
         ans = key;
     }

     
}
return ans; 

    }
}