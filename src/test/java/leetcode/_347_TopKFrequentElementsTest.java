package leetcode;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertIterableEquals;

/*
Given an integer array nums and an integer k, return the k most frequent elements. You may return the answer in any order.

Example 1:
Input: nums = [1,1,1,2,2,3], k = 2
Output: [1,2]

Example 2:
Input: nums = [1], k = 1
Output: [1]

Example 3:
Input: nums = [1,2,1,2,1,2,3,1,3,2], k = 2
Output: [1,2]

Constraints:
1 <= nums.length <= 10^5
-10^4 <= nums[i] <= 10^4
k is in the range [1, the number of unique elements in the array].
It is guaranteed that the answer is unique.
 */

public class _347_TopKFrequentElementsTest {
    private _347_TopKFrequentElements sut = new _347_TopKFrequentElements();

    private static Stream<Arguments> testData() {
        return Stream.of(
                Arguments.of(new int[]{1, 1, 1, 2, 2, 3}, 2, new int[]{1, 2}),
                Arguments.of(new int[]{1}, 1, new int[]{1}),
                Arguments.of(new int[]{1, 2, 1, 2, 1, 2, 3, 1, 3, 2}, 2, new int[]{2, 1}),
                Arguments.of(new int[]{1, 2, 1, 2, 1, 2, 3, 1, 3, 2}, 1, new int[]{2})
        );
    }

    @DisplayName("Top K Frequent Elements")
    @ParameterizedTest(name = "k = {1}: {0} ==> {2}")
    @MethodSource("testData")
    void testTopKFrequent(int[] nums, int k, int[] expected) {
        // ACT - ASSERT
        List<Integer> result = sut.topKFrequent(nums, k);
        int[] actual = result.stream().mapToInt(Integer::intValue).toArray();

        // ASSERT
        assertArrayEquals(expected, actual);
    }
}
