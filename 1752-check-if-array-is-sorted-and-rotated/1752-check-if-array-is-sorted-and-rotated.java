class Solution {
    public boolean check(int[] arr) {
        int c=0;
        if(arr[0]<arr[arr.length-1]){
            c++;
        }
        for (int i = 0; i < arr.length; i++) {
            if (i<arr.length-1 && arr[i]>arr[i+1]){
                c++;
            }
        }
        if (c<2){
            return true;
        }
        return false;
    }
}