class Solution {
    public double findMedianSortedArrays(int[] a, int[] b) {
        int[] arr=new int[a.length+b.length];
        int i=0;
        int j=0;
        int k=0;
        while (i<a.length && j<b.length){
            if(a[i]<b[j]){
                arr[k]=a[i];
                i++;
            }
            else {
                arr[k] = b[j];
                j++;
            }
            k++;
        }
        while (i<a.length){
            arr[k]=a[i];
            k++;
            i++;
        }
        while (j<b.length){
            arr[k]=b[j];
            k++;
            j++;
        }
        if(arr.length%2!=0){
            return arr[arr.length/2];
        }
        return (double) (arr[(arr.length/2)-1]+arr[(arr.length)/2])/2;
    }
}