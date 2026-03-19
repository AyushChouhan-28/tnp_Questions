
class Solution1 {

    public void reverse(int[] arr,int start , int end){
        while(start <end){
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }
    public void rotate(int[] nums, int k) {
       int n = nums.length;
       k = k%n;
      reverse(nums, 0, n-1);
      reverse(nums , 0 , k-1);
      reverse(nums, k, n-1);
    }
}

public class rotateByK {
  public static void main(String[] args) {

    Solution1 sol =new Solution1();
    int[] arra = {1,2,3,4,5,6};
    int k = 3;
     sol.rotate(arra, k);

    for(int n : arra){
      System.out.print(n + " ");
    }
    
  }
}

