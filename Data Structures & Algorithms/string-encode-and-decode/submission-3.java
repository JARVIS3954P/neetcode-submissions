class Solution {

    public String encode(List<String> strs) {
    StringBuilder encodedString = new StringBuilder();

    for (String str : strs) {
        encodedString.append(str.length())
                     .append("~")
                     .append(str);
    }

    return encodedString.toString();
}

    public List<String> decode(String str) {
        List<String> strs = new ArrayList<>();

        int pos = 0;
        while(pos<str.length()){
            String len = "";
            while(str.charAt(pos)!='~'){
                len+=str.charAt(pos++);
            }
            pos++;
            int length = Integer.parseInt(len);
            strs.add(str.substring(pos, pos + length));
            pos += length;
        }
        return strs;
    }
}
