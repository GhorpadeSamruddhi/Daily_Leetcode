class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int sIndex = 0;
        int sLen = s.length();

        for(String currentWord : words){
            for(int wIndex = 0; wIndex < currentWord.length(); wIndex++){
                if(sIndex == sLen || s.charAt(sIndex) != currentWord.charAt(wIndex)){
                    return false;
                }
                sIndex++;
            }
            if (sIndex == sLen){
                return true;
            }
        }
        return false;
    }
}