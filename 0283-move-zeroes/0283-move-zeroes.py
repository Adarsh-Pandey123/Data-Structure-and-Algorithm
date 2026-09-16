class Solution:
    def moveZeroes(self, arr: list[int]) -> None:
        j=0
        for i in range (len(arr)):
            if(arr[i]!=0):
                temp=arr[j]
                arr[j]=arr[i]
                arr[i]=temp
                j=j+1
            
        
        """
        Do not return anything, modify nums in-place instead.
        """
        