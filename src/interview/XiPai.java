package interview;

import java.util.Arrays;
import java.util.Random;

/**
 * 洗牌算法
 * 54张牌随机打乱,使每一张都不在原来的位置
 * 将最后一个数和前面任意 n-1 个数中的一个数进行交换（也可不交换），
 * 然后倒数第二个数和前面任意 n-2 个数中的一个数进行交换
 *
 * for (var i = this.rowCount * this.colCount - 1; i >= 0 ; i--){
 *   var iX = parseInt(i / this.colCount);
 *   var iY = i % this.colCount;
 *
 *   var randNumber = this.rangeRandom(0, i + 1);
 *
 *   var randX = parseInt(randNumber / this.colCount);
 *   var randY = randNumber % this.colCount;
 *
 *  //交换两个位置
 *   var temp = tmpMineMap[iX][iY];
 *   tmpMineMap[iX][iY] = tmpMineMap[randX][randY];
 *   tmpMineMap[randX][randY] = temp;
 * }
 *
 * 作者：Java编程学堂
 * 链接：https://www.zhihu.com/question/27547892/answer/1064577220
 * 来源：知乎
 * @author 齐军林
 * @date 2021/11/25 2:12 下午
 */
public class XiPai {

    public static void main(String[] args) {
        int[] arrays = {1,2,3,4,5,6,7,8,9,10};
        for (int length = arrays.length-1; length >0; length--) {
            Random random = new Random();
            int i = random.nextInt(length);
            // 交换另个元素
           int temp= arrays[i];
            arrays[i] = arrays[length];
            arrays[length]=temp;
        }
        System.out.println(Arrays.toString(arrays));

    }



}
