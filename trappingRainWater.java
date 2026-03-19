class Solution8{
  public int water(int[] nums){
    int water = 0;
    int leftmax = 0;
    int rightmax = 0;
    int i = 0;
    int j = nums.length -1;

    while(i<j){
      leftmax = Math.max(leftmax, i); 
      rightmax += Math.max(rightmax,j);

      if(leftmax <= rightmax){
        water = leftmax - nums[i];
        i++;
      }else if(rightmax < leftmax){
        water += rightmax -nums[j];
        j--; 
      }
    }
    return water;
  }
} 
public class trappingRainWater {
  public static void main(String[] args) {
    Solution8 sol = new Solution8();
    int[] arr = {0,1,0,2,1,0,1,3,2,1,2,1};
    int ans = sol.water(arr);
    System.out.println(ans);
    
  }
}
