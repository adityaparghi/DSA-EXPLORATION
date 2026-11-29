public class MaximumSubArray {

    public int maxArraySum(int[] arr){
        int currentSum = arr[0];
        int maxSum = arr[0];

        for(int i = 1;i<arr.length;i++){
            currentSum = Math.max(arr[i], arr[i] + currentSum);
            maxSum = Math.max(maxSum, currentSum);
        }
        return  maxSum;
        
    }

    public static void main(String[] args){
        MaximumSubArray obj = new MaximumSubArray();
        
        int[] arr = {-2, 1, -3, 4, -1, 2, 1, -5, 4};

        int result = obj.maxArraySum(arr);

        System.out.println("Maximum Subarray Sum: " + result);
    }

}
