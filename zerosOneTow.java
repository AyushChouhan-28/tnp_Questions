class Solution10{
  public int[] zeroOneTwo(int[] arr){
  
    int high = arr.length-1;
    int low = 0;
    int mid = 0;

    while(mid<=high){
      if(arr[mid]== 0){
        int temp = arr[mid];
        arr[mid] = arr[low];
        arr[low] = temp;
        low++;
        mid++;
      }else if(arr[mid] == 1){
        mid++;
      }else{
        int temp = arr[mid];
        arr[mid] = arr[high];
        arr[high] = temp;
        high--;
      }
    }
    return arr;
  }
}
public class zerosOneTow {
  public static void main(String[] args) {
    Solution10 sol = new Solution10();
    int nums[] = {1,2,0,0,1,2};
    int[]ans = sol.zeroOneTwo(nums);


    for(int num : nums){
      System.out.print(num+" ");
    }
  }
}
