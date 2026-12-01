class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,List<String>> list = new HashMap<>();

        for(String word: strs){
            char [] cArr = word.toCharArray();
            Arrays.sort(cArr);
            String c = new String(cArr);
            if(list.containsKey(c)){
                list.get(c).add(word);
            }else{
                list.put(c,new ArrayList<>());
                list.get(c).add(word);
            }
        }

        return new ArrayList<>(list.values());
    }
}