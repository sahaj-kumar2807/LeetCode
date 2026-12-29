class Solution {
    public char nextGreatestLetter(char[] letters, char target) {
        int n = letters.length;
        int start = 0;
        int end = letters.length-1;
        if((int)target>=(int)letters[n-1]){
            return letters[0];
        }
        while(start<=end){
            int middle = start + (end-start)/2;
            if((int)letters[middle]>(int)target){
                end = middle-1;
            }
            else{
                start = middle+1;
            }

        }
        return letters[start];
    }
}