class Solution {
    public boolean hasDuplicate(int[] nums) {
       int[] sortnums = nums.clone();
       Arrays.sort(sortnums);
       for(int i=0,j=1;i<nums.length-1;i++)
       {
        if(sortnums[i]==sortnums[j])
        {return true;}
        j++;
       }
    return false;
}
}