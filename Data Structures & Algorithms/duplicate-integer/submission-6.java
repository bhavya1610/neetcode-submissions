class Solution {
    public boolean hasDuplicate(int[] nums) {
       Set<Integer> ns = new HashSet<>();
       for(int i : nums)
       {
            if(!ns.add(i))
            {
                return true;
            }
       }
       
    return false;
}
}