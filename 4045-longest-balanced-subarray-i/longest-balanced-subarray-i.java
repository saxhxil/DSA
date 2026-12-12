class Solution {
    public int longestBalanced(int[] nums) {
        int n = nums.length;
        int maxi=Integer.MIN_VALUE;
        for(int i =0;i<n;i++){
            HashSet <Integer> evenSet = new HashSet <>();
             HashSet <Integer> oddSet = new HashSet <>();
             int c =0;
            for(int j =i;j<n;j++){
                if(nums[j] % 2 ==0)evenSet.add(nums[j]);
                else oddSet.add(nums[j]);
                c++;
                if(evenSet.size() == oddSet.size()){
                    maxi = Math.max(maxi,c);
                } 
            }
        }
        if(maxi == Integer.MIN_VALUE){
            return 0;
        }
        return maxi;
    }
}