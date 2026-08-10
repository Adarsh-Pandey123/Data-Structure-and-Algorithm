class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int l=0;
        int h=0;
        for (int i = 0; i <weights.length; i++) {
            h+=weights[i];
            l=Math.max(l,weights[i]);
        }
        while (l<=h){
            int mid=l+(h-l)/2;
            if ((check(weights,mid))>days){
                l=mid+1;
            }
            else {
                h=mid-1;
            }
        }
        return l;
    }
    static int check(int[] arr,int t){
        int c=1;
        int sum=0;
        for (int i = 0; i < arr.length; i++) {
            if (sum+arr[i]>t){
                c++;
                sum=arr[i];
            }
            else {
                sum+= arr[i];
            }
        }
        return c;
    }
}