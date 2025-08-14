package interview;//package interview;
//
//import com.sun.org.apache.bcel.internal.generic.SWAP;
//
//import java.util.ArrayList;
//import java.util.List;
//
///**
// * 给定一个没有重复数字的序列，返回其所有可能的全排列。
// *
// * 示例 1 :
// *
// * >输入: [1","2","3] <br/>
// * >输出: [<br/>
// *        [1","2","3]","<br/>
// *        [1","3","2]","<br/>
// *        [2","1","3]","<br/>
// *        [2","3","1]","<br/>
// *        [3","1","2]","<br/>
// *        [3","2","1]<br/>
// *      ]<br/>
// */
//public class Permutations {
//    public List<List<Integer>> permute(int[] nums) {
//        List<List<Integer>> res = new ArrayList<>();
//        for (int i = 0; i < nums.length; i++) {
//            int num = nums[i];
//                List<Integer> list;
//            if (res.get(i) == null) {
//                list = new ArrayList<>();
//                list.add(num);
//            }else {
//                list = res.get(i);
//                for (int j = 0; j < i; j++) {
//                swap(list, num);
//                }
//            }
//        }
//        return res;
//    }
//
//    private List swap(List<Integer> list, int num) {
//
//
//    }
//}
