// SPDX-License-Identifier: AGPL-3.0-only
/*
 *    https://leetcode.com/problems/add-two-numbers
 *    Author:  Miquéias Alves Medeiros <https://github.com/miqu3iasg>
 *    Created: 2026-12-02 22:45:12
 */

import java.util.*;

/**
 * Adds two numbers represented as linked lists of digits in reverse order.
 *
 * <p>The problem is as if it were a sum on paper: you add column by column, from right to left, carrying the excess
 * value to the next column when it is greater than nine. The {@code carry} starts at zero, and it is replaced by
 * the excess of the previous number.
 *
 * <p>Each {@code ListNode} save a number backwards, and it helps, because the first number is already the first node that
 * we are looking for.
 *
 * <p>{@code dummy} is a fake node, used to mark the start of the list. {@code tail} points always to the last node, where
 * the next digit will be append. At the end, {@code return dummy.next} just skips the fake node and returns the
 * response list.
 *
 * <p>The {@code while} loop continues as long as there's any digit in {@code p} or {@code q} or as long as there's any
 * carry. On each loop:
 *
 * <ul>
 *   <li>Takes the digits {@code x} and {@code y}. If there's no digit, uses zero.</li>
 *   <li>Add {@code carry + x + y}.</li>
 *   <li>Separate the result. e.g. if {@code sum} is 17, {@code sum / 10} is 1 (carry), and {@code sum % 10} is 7
 *       (remaining).</li>
 *   <li>Create a new list with the remaining digit and move foward {@code p} and {@code q}.</li>
 * </ul>
 *
 * @author Miquéias Alves Medeiros
 * @version 1.0
 * @see <a href="https://medium.com/@AlexanderObregon/solving-the-add-two-numbers-problem-on-leetcode-java-solutions-walkthrough-5d6f719c0f74">Solving Add Two Numbers.</a>
 * @see <a href="https://neetcode.io/solutions/add-two-numbers">Add Two Numbers - Explanation.</a>
 */
class Solution {
    /**
     * Adds two numbers represented by linked lists and returns their sum as a new linked list.
     *
     * @param l1 the first number, with its digits stored in reverse order
     * @param l2 the second number, with its digits stored in reverse order
     * @return a new linked list representing the sum, also in reverse order
     */
    public ListNode solve(ListNode l1, ListNode l2) {
        ListNode p = l1;
        ListNode q = l2;

        int carry = 0;

        ListNode dummy = new ListNode();
        ListNode tail = dummy;

        while (p != null || q != null || carry != 0) {
            int x = p != null ? p.val : 0;
            int y = q != null ? q.val : 0;

            int sum = x + y + carry;

            carry = sum / 10; // takes the first place of the number.

            int remainder = sum % 10; // takes the remaining place of the number.

            // This creates a list node progressively and sucessively, e.g. a -> b -> c -> null.
            tail.next = new ListNode(remainder);

            tail = tail.next;

            if (p != null) {
                p = p.next;
            }
            if (q != null) {
                q = q.next;
            }
        }

        return dummy.next;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        check(sol.solve(ln(2, 4, 3), ln(5, 6, 4)), ln(7, 0, 8));
        check(sol.solve(ln(0), ln(0)), ln(0));
        check(sol.solve(ln(9, 9, 9, 9, 9, 9, 9), ln(9, 9, 9, 9)), ln(8, 9, 9, 9, 0, 0, 0, 1));
    }

    static void check(Object got, Object want) {
        System.out.println(
                Objects.deepEquals(got, want)
                        ? "PASS"
                        : "FAIL: " + Arrays.deepToString(new Object[] {got}));
    }

    /**
     * Helper method for the exercise to create a singly linked list from the given integer values.
     *
     * @param values the values to be stored in the linked list, in order
     * @return the head of the newly created linked list, or {@code null} if no values are provided
     */
    static ListNode ln(int... values) {
        ListNode dummy = new ListNode();
        ListNode current = dummy;

        for (int value : values) {
            current.next = new ListNode(value);
            current = current.next;
        }

        return dummy.next;
    }
}

// Definition for singly-linked list.
class ListNode {
    int val;
    ListNode next;

    ListNode() {}

    ListNode(int val) {
        this.val = val;
    }

    ListNode(int val, ListNode next) {
        this.val = val;
        this.next = next;
    }

    // Local helpers, not part of the LeetCode definition. Do not submit.
    // They compare and print the whole list by value, starting at this node.

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof ListNode)) return false;
        ListNode a = this;
        ListNode b = (ListNode) o;
        while (a != null && b != null) {
            if (a.val != b.val) return false;
            a = a.next;
            b = b.next;
        }
        return a == null && b == null;
    }

    @Override
    public int hashCode() {
        int h = 1;
        for (ListNode n = this; n != null; n = n.next) h = 31 * h + n.val;
        return h;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (ListNode n = this; n != null; n = n.next) {
            sb.append(n.val);
            if (n.next != null) sb.append(", ");
        }
        return sb.append("]").toString();
    }
}
