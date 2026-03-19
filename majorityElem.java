class Solution7{
  public int element(int[] nums){
    int ele = 0;
    int count = 0;

    for (int i = 0; i < nums.length; i++) {

        if(count == 0)ele = nums[i];

        if(ele == nums[i]){
          count++;
        }else {
          count--;
        }
    }
    int count2 =0 ;
    for (int num : nums) {
          for (int num1 : nums) {
          if(num1 == ele)count2++;
          }
    }
    return(count2 >= nums.length/3)?ele:-1;
  }
}
public class majorityElem {
  public static void main(String[] args) {
    Solution7 sol = new Solution7();
    int[] arr = {3,3,3,4,5,3};
    int ans = sol.element(arr);
    System.out.println(ans);
  }
  
}
