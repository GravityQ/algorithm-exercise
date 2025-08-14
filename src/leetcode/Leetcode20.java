package leetcode;

import java.util.Stack;

/**
 * 给定一个只包括 '('，')'，'{'，'}'，'['，']' 的字符串 s ，判断字符串是否有效。
 * <p>
 * 有效字符串需满足：
 * <p>
 * 左括号必须用相同类型的右括号闭合。
 * 左括号必须以正确的顺序闭合。
 * <p>
 * 链接：https://leetcode-cn.com/problems/valid-parentheses
 *
 * @author qijunlin
 * @date 2021/4/19 2:00 下午
 */

public class Leetcode20 {

    public static void main(String[] args) {
        String s = "()[(){}]{}";
        Leetcode20 leetcode20 = new Leetcode20();
        System.out.println(leetcode20.isValid(s));
    }

    /**
     * 思路:
     * 定义一个栈,新的元素对比栈顶元素,如果匹配则出栈
     * 最后判断栈是否为空
     *
     * @param s
     * @return
     */
    public boolean isValid(String s) {
        Stack<String> stack = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            String str = s.substring(i, i + 1);
            if (stack.isEmpty()) {
                stack.push(str);
            } else if ("(".equals(stack.peek()) && ")".equals(str)) {
                stack.pop();
            } else if ("[".equals(stack.peek()) && "]".equals(str)) {
                stack.pop();
            } else if ("{".equals(stack.peek()) && "}".equals(str)) {
                stack.pop();
            }else {
                stack.push(str);
            }
        }
        return stack.isEmpty();
    }
}
