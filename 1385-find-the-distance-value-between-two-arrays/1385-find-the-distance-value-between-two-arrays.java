class Solution {
    public int findTheDistanceValue(int[] arr1, int[] arr2, int d) {
        Arrays.sort(arr2);
        int c=0;
        for(int i=0;i<arr1.length;i++){
            int value=b(arr2,arr1[i]);
            boolean tr=true;
            if(value<arr2.length && Math.abs(arr2[value]-arr1[i])<= d){
                tr=false;
            }
            if(value>0 && Math.abs(arr2[value-1]-arr1[i])<= d){
                tr=false;
            }
            if(tr){
                c++;
            }
        }
        return c;
    }
    static int b(int[] arr2,int t){
        int l=0;
        int r=arr2.length-1;
        while(l<r){
            int mid=l+(r-l)/2;
            if(arr2[mid]<t){
                l=mid+1;
            }else{
                r=mid;
            }
        }
        return l;
    }
}