class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {

        int n = nums.length;

        Map<Integer, Integer> hm = new HashMap<>();

        for(int i = 0 ; i < n ; i++){

            if(hm.containsKey(nums[i])){

                int idx = hm.get(nums[i]);

                int diff = Math.abs(i - idx);

                if(diff < k + 1) return true;
                
            }

            hm.put(nums[i], i);

        }
        
        return false;

    }
    
}