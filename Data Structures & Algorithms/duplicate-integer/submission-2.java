// class Solution {
//     public boolean hasDuplicate(int[] nums) {
//         int n=nums.length;
//         for(int i=0;i<n;i++){
//             for(int j=i+1;j<n;j++){
//                 if(nums[i]==nums[j]){
//                     return true;
//                 }
//             }
//         }
//         return false;
//     }
// }
// class Solution {
//     public boolean hasDuplicate(int[] nums) {
//         int n=nums.length;
//         Arrays.sort(nums);
//         for(int i=0;i<n-1;i++){
//             if(nums[i]==nums[i+1]){
//                 return true;
//             }
//         }
//         return false;
//     }
// }
class Solution {
    public boolean hasDuplicate(int[] nums) {
        int n=nums.length;
        HashSet<Integer> s=new HashSet<>();
        for(int i=0;i<n;i++){
           if(!s.add(nums[i])){
            return true;
           }
        }
        return false;
    }
}
