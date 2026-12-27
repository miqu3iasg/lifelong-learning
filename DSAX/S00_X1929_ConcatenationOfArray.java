// SPDX-License-Identifier: AGPL-3.0-only
/*
 *    https://leetcode.com/problems/concatenation-of-array
 *    Author:  Miquéias Alves Medeiros <https://github.com/miqu3iasg>
 *    Created: 2026-12-26 18:41:55
 */

import java.util.*;

/**
 * Create an array twice the size of the original and duplicates it.
 *
 * <p>Given an array {@code nums} of size {@code n}, once duplicated its size, we can split it into
 * two parts. At the first part we got the original array itself, and here, we need just to copy the
 * values to the new response array {@code ans}.
 *
 * <p>Since the second half begins after the maximum size of the original {@code nums}, we just copy
 * the values after that, in that case, at {@code n + i} position.
 *
 * @version 1.0
 */
class Solution {
  /**
   * Duplicates the elements of the given array into a new array twice its size.
   *
   * <p>Each element at index {@code i} in {@code nums} is copied to positions {@code i} and {@code
   * n + i} in the resulting array, where {@code n} is the length of {@code nums}.
   *
   * @param nums the original array whose elements will be duplicated
   * @return a new array containing two consecutive copies of {@code nums}
   * @implNote The original array is not modified.
   */
  public int[] solve(int[] nums) {
    int n = nums.length;
    int[] ans = new int[2 * n];
    for (int i = 0; i < n; i++) {
      ans[i] = nums[i];
      ans[i + n] = nums[i];
    }
    return ans;
  }

  public static void main(String[] args) {
    Solution sol = new Solution();
    check(sol.solve(new int[] {1, 4, 1, 2}), new int[] {1, 4, 1, 2, 1, 4, 1, 2});
    check(sol.solve(new int[] {22, 21, 20, 1}), new int[] {22, 21, 20, 1, 22, 21, 20, 1});
  }

  static void check(Object got, Object want) {
    System.out.println(
        Objects.deepEquals(got, want)
            ? "PASS"
            : "FAIL: " + Arrays.deepToString(new Object[] {got}));
  }
}
