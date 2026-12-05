// SPDX-License-Identifier: AGPL-3.0-only
/*
 *    https://leetcode.com/problems/two-sum
 *    Author:  Miquéias Alves Medeiros <https://github.com/miqu3iasg>
 *    Created: 2026-12-02 22:45:12
 */

import java.util.*;

/**
 * Adds two numbers represented as linked lists of digits in reverse order.
 *
 * <p>Work in progress
 *
 * @version 1.0
 */
class Solution {
    public ListNode solve(ListNode l1, ListNode l2) {
        ListNode p = l1;
        ListNode q = l2;

        int carry = 0;

        /*
         * TODO: If both node lists end, and I still have a carry, it just disappears. I need to check
         * if there's any pending carry before finish the execution
         */
        while (p != null || q != null) {

            /*
             * TODO: I can't do that because if p.val or q.val be null, it'll throw an error.
             * I need to create some rule like: "if p exists, use p.val, otherwise, use 0", and.
             * do the same thing for q.
             */
            int sum = p.val + q.val + carry;

            carry = sum / 10;

            int remainder = sum % 10;

            /*
             * I need to build an output list node. How am I going to do this? I don't have a clue.
             */
            ListNode list = new ListNode(remainder);

            p = p.next;
            q = q.next;
        }

        return null;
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
