class Solution{
  public int missingValue(int[] arr){
    int n = arr.length;
      int sum = 0;

    for (int i = 0; i < n; i++) {
         sum += arr[i];
    }

    int actualSum = n*(n+1)/2;

    int value = actualSum - sum; 

    return value;
  }
}

class missingNumber{
  public static void main(String[] args) {
    Solution sol = new Solution();
    int [] arr = {0,2,3,5,4};
    int ans = sol.missingValue(arr);
    System.out.println(ans);
  }
}