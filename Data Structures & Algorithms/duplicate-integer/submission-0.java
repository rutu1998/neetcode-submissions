class Solution {
    public boolean hasDuplicate(int[] nums) {
        int arraysize=nums.length;
        HashSet<Integer> h= new HashSet<>();

        for (int i=0;i<arraysize;i++){
            h.add(nums[i]);
        }
        if(h.size() < arraysize)
        {
            return true;
        }
        return false;
    }
}