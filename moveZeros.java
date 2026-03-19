class Solution2{
  public void zeros(int[] nums){
    int i =0;
    int j = 0;
    while(j < nums.length){
      if(nums[j] != 0){
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j]  = temp;
        i++;
        j++;
      }else{
        j++;
      }

    }
  }
}
public class moveZeros {
  public static void main(String[] args) {
    int[] arr = {0,0,1,2};
    Solution2 sol = new Solution2();
    sol.zeros(arr);

    for(int num : arr){
      System.out.print(num + " ");
    }
  }
}
