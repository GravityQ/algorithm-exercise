package leetcode;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

/**
 * 给定一个字符串，请你找出其中不含有重复字符的 最长子串 的长度。
 * https://leetcode-cn.com/problems/longest-substring-without-repeating-characters/
 * @author qijunlin
 * @date 2020/12/5 3:11 下午
 */

public class Leetcode3 {
    public static void main(String[] args) {
        String s = "abcacbcbb";
        Leetcode3 leetcode3 = new Leetcode3();
        System.out.println(leetcode3.lengthOfLongestSubstring(s));
        System.out.println(leetcode3.lengthOfLongestSubstringGun(s));
        System.out.println(leetcode3.copy(s));
    }

    public int lengthOfLongestSubstring(String s) {
        if (s == null || s.length() == 0) {
            return 0;
        }
        char[] chars = s.toCharArray();
        int num = 0;
        StringBuilder sub = new StringBuilder();
        for (int i = 0; i < chars.length; i++) {
            for (int j = 0; j < sub.length(); j++) {
                if (sub.charAt(j) == chars[i]) {
                    sub = new StringBuilder(sub.substring(j + 1));
                }
            }
            sub = sub.append(chars[i]);
            num = Math.max(sub.length(), num);
        }
        return num;
    }

    /**
     * 官方解法
     *
     * @param s
     * @return
     */
    public int lengthOfLongestSubstringGun(String s) {
        // 哈希集合，记录每个字符是否出现过
        Set<Character> occ = new HashSet<Character>();
        int n = s.length();
        // 右指针，初始值为 -1，相当于我们在字符串的左边界的左侧，还没有开始移动
        int rk = -1, ans = 0;
        for (int i = 0; i < n; ++i) {
            if (i != 0) {
                // 左指针向右移动一格，移除一个字符
                occ.remove(s.charAt(i - 1));
            }
            while (rk + 1 < n && !occ.contains(s.charAt(rk + 1))) {
                // 不断地移动右指针
                occ.add(s.charAt(rk + 1));
                ++rk;
            }
            // 第 i 到 rk 个字符是一个极长的无重复字符子串
            ans = Math.max(ans, rk - i + 1);
        }
        return ans;
    }

    public int copy(String s) {
        if (s == null) {
            return 0;
        }
        int n = s.length();
        HashSet<Character> hashSet = new HashSet<>();
        // 右指针
        int rk = 0, ans = 0;
        for (int i = 0; i < n; i++) {
            if (i != 0) {
                hashSet.remove(s.charAt(i - 1));
            }
            while (rk  < n && !hashSet.contains(s.charAt(rk))) {
                hashSet.add(s.charAt(rk));
                rk++;
            }
            ans = Math.max(ans, rk - i);
        }
        return ans;
    }
    /**
     * 2022年1月5日，高德二面面试题
     * 字符串中没有重复字串长度
     * abcabcbb
     *
     * @param str
     * @return
     */
    public static int solution(String str) {
        if (str == null || str.length() == 0) {
            return 0;
        }
        int res = 0;
        int max = 0;
        HashMap<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (map.containsKey(Character.valueOf(c))) {
                res = Math.max(res, max);
                max = i - map.get(Character.valueOf(c));
                map.put(Character.valueOf(c), i);
            } else {
                map.put(Character.valueOf(c), i);
                max++;
            }
        }
        return res;
    }
}
