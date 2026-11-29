class Solution {
    public int[] replaceElements(int[] arr) {
        int [] a=new int [arr.length];
        
        for(int i=0;i<arr.length-1;i++)
        {
            int max=arr[i+1];
            for(int j=i+1;j<arr.length;j++){
            if(arr[j]>max)
           {
            
            max=arr[j];
           }
            }
             a[i]=max;
      }
          
        a[arr.length-1]=-1;
        return a;
    }
}