class Solution3{
  public int maxSum(int[] arr){
    int maxsum = Integer.MIN_VALUE;
    int sum = 0;
    for (int i = 0; i < arr.length; i++) {
        sum += arr[i];
        maxsum =  Math.max(maxsum, sum);
        if(sum<= 0)sum = 0;
        
    }
    return maxsum;
  } 
} 
public class maxSubArray {
  public static void main(String[] args) {
    Solution3 sol = new Solution3();
    int[] arr = {-2,1,-3,4,-1,2,1,-5,4};
    int ans = sol.maxSum(arr);
    System.out.println(ans);

  }
}
