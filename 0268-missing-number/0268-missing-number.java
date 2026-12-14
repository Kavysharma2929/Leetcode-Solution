//using bruteforce
// class Solution {
//     public int missingNumber(int[] nums) {
//         int n=nums.length;
//         for(int i=0;i<=n;i++){
//             int count=0;
//             for(int j=0;j<nums.length;j++){
//                 if(i==nums[j]) count++;
//             }
//             if(count==0) return i;
//         }
//         return -1;
//     }
// }


//using xor
// class Solution {
//     public int missingNumber(int[] nums) {
//         int n=nums.length;
//        int xor=n;
//        for(int i=0;i<n;i++){
//         xor=xor^i^nums[i];

//        }
//        return xor;
//     }
// }



class Solution {
    public int missingNumber(int[] nums) {
        int n=nums.length;
        int xor=n;
        for(int i=0;i<n;i++){
            xor=xor^i^nums[i];
        }
        return xor;
    }
}