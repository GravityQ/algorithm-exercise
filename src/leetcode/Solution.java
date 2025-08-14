package leetcode;

/**
 * @author qijunlin
 * @date 2021/3/22 8:17 下午
 */

public class Solution {
    public static void main(String[] args) {
        int[] array = {5, 7, 8, 1,2, 3, 4};
        System.out.println(solution(array, 6, 0, array.length-1));
        System.out.println(solution(array, 3, 0, array.length-1));

    }

    public static int solution(int[] array, int key, int start, int end) {
        if (array[start] == key) {
            return start;
        }
        int mid = (start + end) / 2;
        if (key <= array[end] && key >= array[end]) {
            solution(array, key, mid, end);
        }
        if (key >= array[start] && key <= array[end]) {
            solution(array, key, start, mid);
        }
        if (key >= array[start] && key >= array[end]) {
            solution(array, key, start, mid);
        }
        if (key <= array[start] && key <= array[end]) {
            solution(array, key, mid, end);
        }
        return -1;
    }
}
