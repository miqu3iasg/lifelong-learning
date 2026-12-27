// SPDX-License-Identifier: AGPL-3.0-only
/*
 *    https://leetcode.com/problems/add-two-numbers
 *    Author:  Miquéias Alves Medeiros <https://github.com/miqu3iasg>
 *    Created: 2026-12-26 19:46:46
 *    Recall #01 (previously solved).
 *
 *    I made attention mistakes is this recall, mainly about the verfications about NPE and the creation of the dummy
 *    list, where you need to advance the tail to the current value of the list node. Beyond that, this solution is not
 *    that performative, and for the next recall (#02), I need to improve my attention lapses and maybe improve performance.
 */

import java.util.*;

class Solution {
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

      carry = sum / 10;
      int remainder = sum % 10;

      tail.next = new ListNode(remainder);
      tail = tail.next;

      // Avoid null pointer exception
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
    check(
        sol.solve(
            new ListNode(1, new ListNode(2, new ListNode(3))),
            new ListNode(4, new ListNode(5, new ListNode(6)))),
        new ListNode(5, new ListNode(7, new ListNode(9))));
  }

  static void check(Object got, Object want) {
    System.out.println(
        Objects.deepEquals(got, want)
            ? "PASS"
            : "FAIL: " + Arrays.deepToString(new Object[] {got}));
  }

  // Definition for singly-linked list.
  // I made this class static just to make my tests easier.
  static class ListNode {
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
}
