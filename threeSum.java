import java.util.*; 

class solution{

  public List<List<Integer>> sum(int[] arr, int n){
    List<List<Integer>> ans = new ArrayList<>();
    Arrays.sort(arr);
    for (int i = 0; i < n; i++) {
      if(i>0 && arr[i] == arr[i-1]) continue;

      int left =i+1; int right = n-1;

      while(left<right){
        int sum = arr[i]+arr[left]+ arr[right];

        if(sum==0){
          ans.add(Arrays.asList(arr[i], arr[left], arr[right]));
        
        while(left<right && arr[left] == arr[left+1])left++;

        while(left<right && arr[right] == arr[right-1])right--;
        }
        else if(sum<0)left++;
        else right--;
      }
    }
    return ans;
  }
}
public class threeSum {
  public static void main(String[] args) {
    int ar[] = {-2,-2,-2,-1,-1,-1,0,0,0,2,2,2};
    int n = ar.length;

    solution obj = new solution();

    List<List<Integer>> sol = obj.sum(ar, n);

    for (List<Integer> triplet : sol) {
      for (int num : triplet){ System.out.print(num + " ");}
        System.out.println();
      
    }
  }
}
