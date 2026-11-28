class Solution {
    public boolean isAnagram(String s, String t) {
        char[] sS= s.toCharArray();
        Arrays.sort(sS);

        char[] tT= t.toCharArray();
        Arrays.sort(tT);

        if(
            (Arrays.toString(sS)).equalsIgnoreCase(Arrays.toString(tT))
        ){
            return true;
        } else{
            return false;
        }
    }
}
