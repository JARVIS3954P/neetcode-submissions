class Solution {
    public int[] productExceptSelf(int[] nums) {
        int totalZero=0;
        int totalProduct = 1;
        for(int num:nums){
            if(num==0) {
                totalZero++;
                continue;
            }
            totalProduct*= num;
        }

        for(int i = 0; i<nums.length; i++){
            if(totalZero>=2){
                nums[i]=0;
            }else if(totalZero==1){
                if(nums[i] == 0) {
                    nums[i]=totalProduct;
                }else{
                    nums[i]=0;
                }
            }else{
                nums[i] = totalProduct/nums[i];
            }
        }
        return nums;
    }
}  
