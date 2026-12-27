// SPDX-License-Identifier: AGPL-3.0-only
/*
 *    https://leetcode.com/problems/two-sum
 *    Author:  Miquéias Alves Medeiros <https://github.com/miqu3iasg>
 *    Created: 2026-12-26 19:23:43
 *    Recall #01 (previously solved).
 *
 *    In the next recall (#02), explore an index-array-based solution to improve performance.
 */

import java.util.*;

class Solution {
  public int[] solve(int[] nums, int target) {
    HashMap<Integer, Integer> seen = new HashMap<Integer, Integer>();
    for (int i = 0; i < nums.length; i++) {
      int complement = target - nums[i];
      if (seen.containsKey(complement)) return new int[] {seen.get(complement), i};
      seen.put(nums[i], i);
    }
    return new int[] {};
  }

  public static void main(String[] args) {
    Solution sol = new Solution();
    check(sol.solve(new int[] {2, 7, 11, 15}, 9), new int[] {0, 1});
    check(sol.solve(new int[] {3, 2, 4}, 6), new int[] {1, 2});
    check(sol.solve(new int[] {3, 3}, 6), new int[] {0, 1});
  }

  static void check(Object got, Object want) {
    System.out.println(
        Objects.deepEquals(got, want)
            ? "PASS"
            : "FAIL: " + Arrays.deepToString(new Object[] {got}));
  }
}
