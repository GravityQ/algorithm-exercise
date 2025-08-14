package leetcode;

import java.util.Stack;

/**
 * 设计一个支持 push ，pop ，top 操作，并能在常数时间内检索到最小元素的栈。
 * <p>
 * push(x) —— 将元素 x 推入栈中。
 * pop() —— 删除栈顶的元素。
 * top() —— 获取栈顶元素。
 * getMin() —— 检索栈中的最小元素。
 * <p>
 * <p>
 * 链接：https://leetcode-cn.com/problems/min-stack
 *
 * @author qijunlin
 * @date 2021/4/19 5:57 下午
 */

public class Leetcode155 {
    public static void main(String[] args) {
        MinStack minStack = new MinStack();
        minStack.push(-2);
        minStack.push(0);
        minStack.push(-3);
        System.out.println(minStack.getMin());
        minStack.pop();
        minStack.top();
        minStack.getMin();


    }

    static class MinStack {
        private Stack<Integer> stack = new Stack();
        private Stack<Integer> helpStack = new Stack();

        /**
         * initialize your data structure here.
         */
        public MinStack() {

        }


        public void push(int val) {
            stack.push(val);
            if (helpStack.isEmpty()|| val <= helpStack.peek()) {
                helpStack.push(val);
            }
        }

        public void pop() {
            if (stack.peek().equals(helpStack.peek())) {
                helpStack.pop();
            }
            stack.pop();
        }

        public int top() {
            return stack.peek();
        }

        public int getMin() {
            return helpStack.peek();
        }
    }
}
