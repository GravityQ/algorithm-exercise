package interview;

import java.util.ArrayList;
import java.util.Arrays;

/**
 * 有二维数组
 * 3 6
 * 2 8
 * 1 4
 * 删除有重复区域的,比如3,6在2,8范围内
 *
 * @author 齐军林
 * @date 2021/7/30 12:05 下午
 */
public class ByteDance {
    public static void main(String[] args) {
        int[][] array = {{3, 7}, {3, 6}, {2, 8}, {1, 4}};
        System.out.println(Arrays.deepToString(solution(array)));

    }

    static int[][] solution(int[][] array) {

        //1.使用hashset 2.使用arraylist 3.是用数组
        ArrayList<Integer> indexs = new ArrayList<>();
//        HashSet<Integer> indexs = new HashSet<>();
        for (int i = 0; i < array.length; i++) {
            if (indexs.contains(i)) {
                continue;
            }
            for (int j = i + 1; j < array.length; j++) {
                if (array[i][0] <= array[j][0] && array[i][1] >= array[j][1]) {
                    indexs.add(j);
                } else if (array[i][0] >= array[j][0] && array[i][1] <= array[j][1]) {
                    indexs.add(i);
                    break;
                }

            }
        }
        int[][] res = new int[array.length - indexs.size()][2];
        int k = 0;
        for (int i = 0; i < array.length; i++) {
            if (indexs.contains(i)) {
                continue;
            }
            res[k][0] = array[i][0];
            res[k][1] = array[i][1];
            k++;
        }
        return res;
    }


}
