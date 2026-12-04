class Solution {
    public boolean isAnagram(String s, String t) {
          boolean ans = false; 
          char[] Arr1 = s.toCharArray();
          Arrays.sort(Arr1);
          char[] Arr2 = t.toCharArray();
          Arrays.sort(Arr2);

        if(Arr1.length == Arr2.length)
        {
           if(Arrays.equals(Arr1,Arr2))
           {
            ans = true;
           }
        }
        else{
            ans = false;
        }
    return ans;
    }
}
