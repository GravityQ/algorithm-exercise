package interview;

/**
 * n*m二维数组中查找数：
 *
 * 1、数组从上到下递增
 *
 * 2、数组从左到右递增
 *
 * 判断数组中是否存在 整数t
 * 1 2 5 7
 * 2 4 7 9
 * 3 6 8 10
 *
 * @author 齐军林
 * @date 2021/12/9 10:55 上午
 */
public class Kuaishou1 {

    public boolean solution(int[][] array,int target){
        int j=0;
        for(int i=array[0].length-1;i>0;i--){
            if(array[0][i]>target){
                continue;
            }
            while(j<array.length){
                if(array[j][i]==target){
                    return true;
                }
                if(array[j][i]<target){
                    j++;
                }
                if(array[j][i]>target){
                    break;
                }
            }
        }
        return false;
    }
}
