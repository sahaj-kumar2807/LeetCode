class Solution {
    public boolean isPalindrome(String s) {
        String a = "";
        s = s.replaceAll("[^a-zA-Z0-9]","");
        s = s.replace(" ","");
        s = s.toLowerCase();
        for(int i=s.length()-1;i>=0;i--){
            a += s.charAt(i);
        }
        if(a.equals(s)) return true;
        else return false;
    }
}