// SPDX-License-Identifier: AGPL-3.0-only
/*
 *    https://leetcode.com/problems/contains-duplicate
 *    Author:  Miquéias Alves Medeiros <https://github.com/miqu3iasg>
 *    Created: 2026-12-28 21:52:34
 */

import java.util.*;

/**
 * Provides a solution to the LeetCode {@code Contains Duplicate} problem.
 *
 * <p>The {@link #solve(int[])} method determines whether an integer array contains at least one
 * repeated value. The solution uses a {@link HashSet} to track previously encountered elements,
 * where {@code n} is the length of the input array.
 *
 * <p>Each invocation of {@code solve} creates its own {@link HashSet}, so no mutable state is
 * shared between invocations.
 *
 * @see <a href="https://leetcode.com/problems/contains-duplicate/">LeetCode: Contains Duplicate</a>
 * @version 1.0
 */
class Solution {
  /**
   * Determines whether the given array contains duplicate values.
   *
   * <p>Uses a {@link HashSet} to keep track of previously encountered elements. If an element
   * cannot be added to the set, it means that it has already been encountered, and the method
   * immediately returns {@code true}.
   *
   * <p>Pre-allocating a fixed memory size avoids resizes from Java. The trade-off is that this can
   * allocate more memory than necessary, wasting capacity. For this specific problem, this can
   * improve performance, but thinking about large projects and larger input values, this might not
   * be the best alternative.
   *
   * <p>In addition, using {@link HashSet} instead of {@link java.util.HashMap} can be slightly
   * faster, even though the {@code HashSet} implementation uses {@code HashMap} internally, because
   * you don't use unnecessary index and you don't need to do a separate lookup.
   *
   * <p>We are multiplying it by two because, with that, we'll have twice the size to make
   * allocations without having to resize.
   *
   * @param nums the array of integers to check for duplicate values
   * @return {@code true} if the array contains duplicate values; {@code false} otherwise
   */
  public boolean solve(int[] nums) {
    HashSet<Integer> seen = new HashSet<Integer>(nums.length * 2);
    for (int num : nums) {
      if (!seen.add(num)) return true;
    }
    return false;
  }

  public static void main(String[] args) {
    Solution sol = new Solution();

    check(sol.solve(new int[] {1, 2, 3, 1}), true);
    check(sol.solve(new int[] {1, 2, 3, 4}), false);
    check(sol.solve(new int[] {1, 1, 1, 3, 3, 4, 3, 2, 4, 2}), true);
    check(sol.solve(new int[] {0, 4, 5, 0, 3, 6}), true);
    check(sol.solve(new int[] {2, 14, 18, 22, 22}), true);
  }

  static void check(Object got, Object want) {
    System.out.println(
        Objects.deepEquals(got, want)
            ? "PASS"
            : "FAIL: " + Arrays.deepToString(new Object[] {got}));
  }
}
