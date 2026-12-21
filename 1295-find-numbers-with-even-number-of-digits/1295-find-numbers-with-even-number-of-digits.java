class Solution {
    public boolean numberHasEven(int num){
        int digcount=0;
        while(num!=0){
            num=num/10;
            digcount++;
        }
        return digcount%2==0;
    }
    public int findNumbers(int[] nums) {
        int evenCount=0;
        for(int i=0;i<nums.length;i++){
            if(numberHasEven(nums[i])){
                evenCount++;
            }
        }
        return evenCount;
    }
}