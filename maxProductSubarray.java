class Solution12{
  public int maxproduct(int[] nums){
    int product = Integer.MIN_VALUE;
    int currProduct = 1;
    for (int i = 0; i < nums.length; i++) {
         currProduct =  nums[i]* currProduct;

         if(currProduct <= 0) currProduct = 1;

         product = Math.max(currProduct,product);
    }
    return product;
  }
}
public class maxProductSubarray {
  public static void main(String[] args) {
    Solution12 sol = new Solution12();
    int[] arr = {-2,1,-3,4,-1,2,1,-5,4};
    int result = sol.maxproduct(arr);
    System.out.println(result);
    
  }
}
