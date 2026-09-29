class Solution {
    public int missingNumber(int[] arr) {
        /*int i=0;
        while (i<arr.length){
            int correct=arr[i];
            if(arr[i]< arr.length && arr[i]!=arr[correct]){
                int swap=arr[correct];
                arr[correct]=arr[i];
                arr[i]=swap;
            }
            else{
                i++;
                
            }

        }
        for (int j = 0; j < arr.length; j++) {
            if(j!=arr[j]){
                return j;
            }


        }
        return arr.length;*/
        int n=arr.length;
        int ac=0;
        int expect=n*(n+1)/2;
        for(int i=0;i<n;i++){
            ac+=arr[i];
        }
        return expect-ac;
    }
        
}
    

