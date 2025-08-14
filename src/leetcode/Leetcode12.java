package leetcode;

/**
 * @author qijunlin
 * @date 2021/3/15 7:26 下午
 */

public class Leetcode12 {
    public static void main(String[] args) {

        System.out.println(new Leetcode12().intToRoman(1683));
    }

    public String intToRoman(int num) {
        // 贪心算法，类似于找零钱
        // 把阿拉伯数字与罗马数字可能出现的所有情况和对应关系，放在两个数组中
        // 并且按照阿拉伯数字的大小降序排列
        int[] nums = {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
        String[] romans = {"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};
        int index = 0;
        StringBuilder result = new StringBuilder();
        while (index < 13) {
            if (num>=nums[index]) {
                result.append(romans[index]);
                num -= nums[index];
            }else {
                index++;
            }
        }
        return result.toString();
    }

}
