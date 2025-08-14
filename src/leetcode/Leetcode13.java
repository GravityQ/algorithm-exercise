package leetcode;

import java.util.HashMap;

/**
 * @author qijunlin
 * @date 2021/3/15 7:26 下午
 */

public class Leetcode13 {
    public static void main(String[] args) {

        System.out.println(new Leetcode13().romanToInt("MCMXLIX"));
    }

    public int romanToInt(String s) {
        HashMap<Character, Integer> map = new HashMap<>();
        map.put('M', 1000);
        map.put('D', 500);
        map.put('C', 100);
        map.put('L', 50);
        map.put('X', 10);
        map.put('V', 5);
        map.put('I', 1);
        char[] chars = s.toCharArray();
        int num = 0;
        for (int i = 0; i < chars.length; ) {
            if (i < chars.length - 1 && map.get(chars[i]) < map.get(chars[i + 1])) {
                num = num + map.get(chars[i + 1]) - map.get(chars[i]);
                i += 2;
                continue;
            }
            num = num + map.get(chars[i]);
            i++;
        }
        return num;
    }

}

