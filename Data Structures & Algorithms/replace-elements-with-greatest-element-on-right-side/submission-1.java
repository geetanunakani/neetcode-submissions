class Solution {
    public int[] replaceElements(int[] arr) {
       int n=arr.length;
       for(int i=0;i<n-1;i++){
        int rmax=arr[i+1];
        for(int j=i+1;j<n;j++){
            rmax=Math.max(rmax,arr[j]);
        }
        arr[i]=rmax;
       }
       arr[n-1]=-1;
       return arr;
    }
}