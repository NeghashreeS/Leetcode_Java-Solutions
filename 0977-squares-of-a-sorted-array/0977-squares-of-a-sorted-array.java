class Solution {
    public int[] sortedSquares(int[] nums) {
       int left=0;
       int right=nums.length-1;
       int[] arr=new int[nums.length];
       int index=nums.length-1;
       while(left<=right){
         int lv=Math.abs(nums[left]);
         int rv=Math.abs(nums[right]);
         int leftsq=nums[left]*nums[left];
         int rightsq=nums[right]*nums[right];
         if(lv<rv){
            arr[index]=leftsq;
            left++;
         }
         else{
            arr[index]=rightsq;
            right--;
         }
         index--;
         Arrays.sort(arr);
       }
       return arr;
        
    }
}