class SumOfEvenMethod
{
    public static int evenArraySum(int nums[])
    {
        int sum=0;
        for(int ele:nums)
        {
            if(ele%2==0){
                sum+=ele;
            }
        }
        return sum;
    }
    public static void main(String args[]){
        SumOfEvenMethod e=new SumOfEvenMethod();
        int[] nums={4,12,35,22,14};
        System.out.println("the Even sum is:"+evenArraySum(nums));
    }

}