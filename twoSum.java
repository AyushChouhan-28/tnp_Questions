class solution5{
  public int sum(int[] nums){
   int i = 0;
   int j = nums.length-1;
    int maxsum = 0;

    while(i < j){
      int sum = nums[i] + nums[j];
      maxsum = Math.max(sum, maxsum);
       if(nums[i]<= nums[j])i++;
       else j++;  
    }
    return maxsum;
  }
}
public class twoSum {
  public static void main(String[] args) {
    solution5 sol = new solution5();
    int[] arr = {4,7,2,5,9};
    int ans = sol.sum(arr);
    System.out.println(ans);
  }
}
