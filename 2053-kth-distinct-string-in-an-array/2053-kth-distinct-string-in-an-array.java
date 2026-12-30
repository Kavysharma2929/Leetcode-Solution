class Solution {
    public String kthDistinct(String[] arr, int k) {
       int n=arr.length;
       int distinct=0;
       for(int i=0;i<n;i++){
        int count=0;
        for(int j=0;j<n;j++){
            if(arr[i].equals(arr[j])) count++;
        }
        if(count==1) distinct++;
        if(distinct==k) return arr[i];
       } 
       return "";
    }
}