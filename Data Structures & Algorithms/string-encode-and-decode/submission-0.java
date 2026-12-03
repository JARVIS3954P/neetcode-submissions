class Solution {

    public String encode(List<String> strs) {
        String encodedString = "";
        for(String str : strs){
            int len = str.length();
            encodedString += Integer.toString(len) + "~" + str;
        }
        return encodedString;
    }

    public List<String> decode(String str) {
        List<String> strs = new ArrayList<>();

        int pos = 0;
        while(pos<str.length()){
            String len = "";
            while(str.charAt(pos)!='~'){
                len+=str.charAt(pos++);
            }
            int length = Integer.parseInt(len);
            strs.add(str.substring(++pos, pos + length));
            pos += length;
        }
        return strs;
    }
}
