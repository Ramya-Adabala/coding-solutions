class Solution {
    public int maxStep(int[] arr) {
        // code here
        int maxi=0;
        int cur=0;
        for(int i=0;i<arr.length-1;i++){
            if(arr[i+1]>arr[i]){
                cur++;
                maxi=Math.max(cur,maxi);
            }
            else{
                cur=0;
            }
        }
        return maxi;
    }
}