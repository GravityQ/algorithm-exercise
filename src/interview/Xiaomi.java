package interview;

/**
 * 小米1面
 * 给定一个无重复值数组,判断这个数组是不是搜索二叉树的后序遍历
 * 搜索二叉树:左节点小于根节点,有节点大于根节点
 * 后序遍历:左右根
 * @author 齐军林
 * @date 2021/11/18 11:35 上午
 */
public class Xiaomi {
    public static void main(String[] args) {
//        int[] arg = {4, 5, 7, 10, 12, 15, 8};
        int[] arg = {9,10, 8};
        boolean b = new Xiaomi().isSearchTree(arg, 0, 2);
        System.out.println(b);
    }
    public boolean isSearchTree(int[] args, int left, int right) {

        if (left >= right) {
            return true;
        }
        int root = args[right];
        // 找到第一个大于根节点的位置
        int mid=-1;
        for (int i = left; i < right; i++) {
            if (args[i] > root) {
                mid=i;
                break;
            }
        }
        //只有左子树
        if (mid == -1) {
            return isSearchTree(args, left, right - 1);
        }

        //判断有右子树全部大于根节点
        for (int i = mid; i < right; i++) {
            if (args[i] < root) {
                return false;
            }
        }
        return isSearchTree(args, left, mid - 1) && isSearchTree(args, mid, right - 1);
    }
}
