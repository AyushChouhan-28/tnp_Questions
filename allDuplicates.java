
import java.util.*;
class Solution6{

  public List duplicate(int[]nums){
    HashSet<Integer>hs =new HashSet<>();
    List<Integer>li = new ArrayList<>();
    for(int num : nums){
      if(hs.contains(num)){
        li.add(num);
        hs.remove(num);
      }else{
        hs.add(num);
      }
    }
    return li;
  }

}
public class allDuplicates {
  public static void main(String[] args) {
    Solution6 sol = new Solution6();
    int[] arr = {2,4,2,3,5,3,4};
    List<Integer> ans = sol.duplicate(arr);

    for (int elem : ans) {
        System.out.println(elem);
    }
  }
}
