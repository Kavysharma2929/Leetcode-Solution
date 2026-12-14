class Solution {
    public int firstUniqChar(String s) {
        int n=s.length();
        int[] freq=new int[256];
        for(int i=0;i<n;i++){
            freq[s.charAt(i)]++;
        }
        for(int j=0;j<n;j++){
                if(freq[s.charAt(j)]==1) return j;
            }
            return -1;
    }
}