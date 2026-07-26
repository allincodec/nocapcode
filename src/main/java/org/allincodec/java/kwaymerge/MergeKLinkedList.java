package org.allincodec.java.kwaymerge;

import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Queue;

/**
 * Merge K Sorted Linked Lists
 *
 * <h2>Problem Statement</h2>
 * Given an array of k sorted linked lists, merge them into a single sorted linked
 * list and return its head. A min-heap holds one candidate node from each list at a
 * time; the smallest is repeatedly extracted and appended to the result, with its
 * successor (if any) pushed back onto the heap.
 *
 * <h3>Example</h3>
 * <pre>
 * lists = [[21,23,42],[1,2,4]] -> [1,2,4,21,23,42]
 * </pre>
 */
public class MergeKLinkedList {

    public ListNode mergeKLists(ListNode[] lists) {
        ListNode resultNode = null;

        if (lists.length < 1) {
            return resultNode;
        }
        // int[] {linkedListIndex, NextNode, CurrentNode}
        Queue<ListNode> minHeap =
                new PriorityQueue<>(Comparator.comparing((ListNode node) -> node.val));
        // first get first node from each linked list
        for (ListNode iHeadNode : lists) {
            minHeap.offer(iHeadNode);
        }

        ListNode resultHeadNode = null;
        while (!minHeap.isEmpty()) {
            ListNode currentNode = minHeap.poll();

            if (currentNode != null && currentNode.next != null) {
                minHeap.offer(currentNode.next);
            }

            if (resultNode == null && currentNode!= null) {
                resultHeadNode = new ListNode(currentNode.val);
                resultNode = resultHeadNode;
            } else {
                resultNode.next = currentNode;
                resultNode = resultNode.next;
            }
        }
        return resultHeadNode;
    }

    static class ListNode {
        int val;
        ListNode next;

        ListNode(int x) {
            val = x;
            next = null;
        }
    }

    public static void main(String[] args) {
        // [[21,23,42],[1,2,4]]
        ListNode l1 = new ListNode(21);
        l1.next = new ListNode(23);
        l1.next.next = new ListNode(42);

        ListNode l2 = new ListNode(1);
        l2.next = new ListNode(2);
        l2.next.next = new ListNode(4);

        MergeKLinkedList mergeKLinkedList = new MergeKLinkedList();
        ListNode result = mergeKLinkedList.mergeKLists(new ListNode[]{l1, l2});
        System.out.println(result);
    }
}
