package leetcode;

import java.util.HashMap;
import java.util.Map;

/**
 * @author qijunlin
 * @date 2020/12/5 2:27 下午
 */

public class LeetcodeLru {

    class Node<K, V> {
        private K k;
        private V v;
        private Node pre;

        private Node next;

        public Node() {
            this.pre = this.next = null;
        }

        public Node(K k, V v) {
            this.k = k;
            this.v = v;
            this.pre = this.next = null;
        }
    }

    // map 负责查找,构建一个双向链表,它里面装的就是一个个node节点
    class DoubleLinkedList<K, V> {
        private Node<K, V> head;
        private Node<K, V> tail;

        public DoubleLinkedList() {
            head = new Node<>();
            tail = new Node<>();
            head.next = tail;
            tail.pre = head;
        }

        public void addHead(Node<K, V> node) {
            head.next.pre = node;
            node.next = head.next;
            head.next = node;
            node.pre = head;
        }

        public void removeNode(Node<K, V> node) {
            node.next.pre = node.pre;
            node.pre.next = node.next;
            node.pre = null;
            node.next = null;
        }

        public Node getLastNode() {
            return this.tail.pre;
        }
    }

    int cap;
    Map<Integer, Node<Integer, Integer>> map;
    DoubleLinkedList<Integer, Integer> doubleLinkedList;

    public LeetcodeLru(int cap) {
        this.cap = cap;
        map = new HashMap<>();
        doubleLinkedList = new DoubleLinkedList<>();
    }

    public int get(int key) {
        if (map.containsKey(key)) {
            //把这个node移到头部
            Node<Integer, Integer> node = map.get(key);
            doubleLinkedList.removeNode(node);
            doubleLinkedList.addHead(node);
            return node.v;
        }
        return -1;
    }

    public void put(int key, int value) {
        if (map.containsKey(key)) {
            Node<Integer, Integer> node = map.get(key);
            node.v = value;
            map.put(key, node);
            doubleLinkedList.removeNode(node);
            doubleLinkedList.addHead(node);
        }else {
            if (map.size() == cap) {
                Node lastNode = doubleLinkedList.getLastNode();
                map.remove(lastNode.k);
                doubleLinkedList.removeNode(lastNode);
                Node<Integer, Integer> node = new Node<>(key, value);
                doubleLinkedList.addHead(node);
                map.put(key, node);
            } else {
                Node<Integer, Integer> node = new Node<>(key, value);
                map.put(key, node);
                doubleLinkedList.addHead(node);
            }
        }
    }
    public static void main(String[] args) {
    }


}
