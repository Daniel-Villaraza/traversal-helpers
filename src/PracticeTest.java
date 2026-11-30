import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.HashSet;
import java.util.Set;

import org.junit.jupiter.api.Test;

public class PracticeTest {

    /**
     * Builds a set holding the given values.
     */
    private static Set<Integer> set(int... values) {
        Set<Integer> result = new HashSet<>();
        for (int value : values) {
            result.add(value);
        }
        return result;
    }

    // ------------------------------------------------------------------
    // Problem 1: allValues
    // ------------------------------------------------------------------

    @Test
    public void allValues_nullTree() {
        // (empty tree)
        assertEquals(set(), Practice.allValues(null));
    }

    @Test
    public void allValues_singleNode() {
        //     42
        TreeNode root = new TreeNode(42);
        assertEquals(set(42), Practice.allValues(root));
    }

    @Test
    public void allValues_noDuplicates() {
        //          25
        //         /  \
        //       -3    17
        //       / \   /
        //      8  91 0
        TreeNode root = new TreeNode(25,
                new TreeNode(-3, new TreeNode(8), new TreeNode(91)),
                new TreeNode(17, new TreeNode(0), null));
        assertEquals(set(25, -3, 17, 8, 91, 0), Practice.allValues(root));
    }

    @Test
    public void allValues_withDuplicates() {
        //           6
        //         /   \
        //       13     6
        //      /  \     \
        //    13   -2    13
        TreeNode root = new TreeNode(6,
                new TreeNode(13, new TreeNode(13), new TreeNode(-2)),
                new TreeNode(6, null, new TreeNode(13)));
        assertEquals(set(6, 13, -2), Practice.allValues(root));
    }

    @Test
    public void allValues_allSame() {
        //       9
        //      / \
        //     9   9
        //    /
        //   9
        TreeNode root = new TreeNode(9,
                new TreeNode(9, new TreeNode(9), null),
                new TreeNode(9));
        assertEquals(set(9), Practice.allValues(root));
    }

    @Test
    public void allValues_zigzag() {
        //    50
        //      \
        //      -14
        //      /
        //    33
        //      \
        //       7
        TreeNode root = new TreeNode(50,
                null,
                new TreeNode(-14,
                        new TreeNode(33, null, new TreeNode(7)),
                        null));
        assertEquals(set(50, -14, 33, 7), Practice.allValues(root));
    }

    // ------------------------------------------------------------------
    // Problem 2: oneChildValues
    // ------------------------------------------------------------------

    @Test
    public void oneChildValues_nullTree() {
        // (empty tree)
        assertEquals(set(), Practice.oneChildValues(null));
    }

    @Test
    public void oneChildValues_singleNode() {
        //     14
        // (a leaf has zero children)
        TreeNode root = new TreeNode(14);
        assertEquals(set(), Practice.oneChildValues(root));
    }

    @Test
    public void oneChildValues_noOneChildNodes() {
        //         31
        //        /  \
        //      -6    12
        //      / \
        //     4   77
        TreeNode root = new TreeNode(31,
                new TreeNode(-6, new TreeNode(4), new TreeNode(77)),
                new TreeNode(12));
        assertEquals(set(), Practice.oneChildValues(root));
    }

    @Test
    public void oneChildValues_leftOnlyAndRightOnly() {
        //          20
        //         /  \
        //        8    -15
        //       /        \
        //      3          44
        TreeNode root = new TreeNode(20,
                new TreeNode(8, new TreeNode(3), null),
                new TreeNode(-15, null, new TreeNode(44)));
        assertEquals(set(8, -15), Practice.oneChildValues(root));
    }

    @Test
    public void oneChildValues_rootHasOneChild() {
        //     -1
        //       \
        //        60
        //       /  \
        //     23    5
        TreeNode root = new TreeNode(-1,
                null,
                new TreeNode(60, new TreeNode(23), new TreeNode(5)));
        assertEquals(set(-1), Practice.oneChildValues(root));
    }

    @Test
    public void oneChildValues_zigzag() {
        //    10
        //    /
        //  -4
        //    \
        //     37
        //     /
        //    2
        TreeNode root = new TreeNode(10,
                new TreeNode(-4,
                        null,
                        new TreeNode(37, new TreeNode(2), null)),
                null);
        assertEquals(set(10, -4, 37), Practice.oneChildValues(root));
    }

    @Test
    public void oneChildValues_repeatedValues() {
        //           7
        //         /   \
        //        7     19
        //       /     /  \
        //      0     7    19
        //                   \
        //                    7
        // (the root 7 has two children, but the 7 below it has one)
        TreeNode root = new TreeNode(7,
                new TreeNode(7, new TreeNode(0), null),
                new TreeNode(19,
                        new TreeNode(7),
                        new TreeNode(19, null, new TreeNode(7))));
        assertEquals(set(7, 19), Practice.oneChildValues(root));
    }

    // ------------------------------------------------------------------
    // Problem 3: countUniqueEvens
    // ------------------------------------------------------------------

    @Test
    public void countUniqueEvens_nullTree() {
        // (empty tree)
        assertEquals(0, Practice.countUniqueEvens(null));
    }

    @Test
    public void countUniqueEvens_singleEven() {
        //     24
        TreeNode root = new TreeNode(24);
        assertEquals(1, Practice.countUniqueEvens(root));
    }

    @Test
    public void countUniqueEvens_singleOdd() {
        //     -13
        TreeNode root = new TreeNode(-13);
        assertEquals(0, Practice.countUniqueEvens(root));
    }

    @Test
    public void countUniqueEvens_allOdd() {
        //        9
        //       / \
        //     -5   21
        //          /
        //        -33
        TreeNode root = new TreeNode(9,
                new TreeNode(-5),
                new TreeNode(21, new TreeNode(-33), null));
        assertEquals(0, Practice.countUniqueEvens(root));
    }

    @Test
    public void countUniqueEvens_noDuplicates() {
        //         14
        //        /  \
        //       3    -10
        //      / \     \
        //    72   0     5
        // (evens: 14, -10, 72, 0)
        TreeNode root = new TreeNode(14,
                new TreeNode(3, new TreeNode(72), new TreeNode(0)),
                new TreeNode(-10, null, new TreeNode(5)));
        assertEquals(4, Practice.countUniqueEvens(root));
    }

    @Test
    public void countUniqueEvens_duplicatesCountOnce() {
        //          4
        //        /   \
        //      16     4
        //     /  \   / \
        //    4   11 16  -9
        // (unique evens: 4, 16)
        TreeNode root = new TreeNode(4,
                new TreeNode(16, new TreeNode(4), new TreeNode(11)),
                new TreeNode(4, new TreeNode(16), new TreeNode(-9)));
        assertEquals(2, Practice.countUniqueEvens(root));
    }

    @Test
    public void countUniqueEvens_negativeAndPositiveAreDifferent() {
        //        -6
        //       /  \
        //      6    -6
        //     /       \
        //   -20        20
        // (unique evens: -6, 6, -20, 20)
        TreeNode root = new TreeNode(-6,
                new TreeNode(6, new TreeNode(-20), null),
                new TreeNode(-6, null, new TreeNode(20)));
        assertEquals(4, Practice.countUniqueEvens(root));
    }

    @Test
    public void countUniqueEvens_allSameEven() {
        //     12
        //       \
        //        12
        //          \
        //           12
        TreeNode root = new TreeNode(12,
                null,
                new TreeNode(12, null, new TreeNode(12)));
        assertEquals(1, Practice.countUniqueEvens(root));
    }

    // ------------------------------------------------------------------
    // Problem 4: hasRepeatedValue
    // ------------------------------------------------------------------

    @Test
    public void hasRepeatedValue_nullTree() {
        // (empty tree)
        assertEquals(false, Practice.hasRepeatedValue(null));
    }

    @Test
    public void hasRepeatedValue_singleNode() {
        //     8
        TreeNode root = new TreeNode(8);
        assertEquals(false, Practice.hasRepeatedValue(root));
    }

    @Test
    public void hasRepeatedValue_noRepeats() {
        //          19
        //         /  \
        //       -8    41
        //       / \   / \
        //      2  33 0  -27
        TreeNode root = new TreeNode(19,
                new TreeNode(-8, new TreeNode(2), new TreeNode(33)),
                new TreeNode(41, new TreeNode(0), new TreeNode(-27)));
        assertEquals(false, Practice.hasRepeatedValue(root));
    }

    @Test
    public void hasRepeatedValue_negativeAndPositiveAreDifferent() {
        //        -9
        //       /  \
        //      9    14
        //          /
        //        -14
        TreeNode root = new TreeNode(-9,
                new TreeNode(9),
                new TreeNode(14, new TreeNode(-14), null));
        assertEquals(false, Practice.hasRepeatedValue(root));
    }

    @Test
    public void hasRepeatedValue_parentAndChild() {
        //       -11
        //       /  \
        //      4    50
        //             \
        //              50
        TreeNode root = new TreeNode(-11,
                new TreeNode(4),
                new TreeNode(50, null, new TreeNode(50)));
        assertEquals(true, Practice.hasRepeatedValue(root));
    }

    @Test
    public void hasRepeatedValue_oppositeSubtrees() {
        //          30
        //         /  \
        //       12    -5
        //      /  \     \
        //    66    9     66
        TreeNode root = new TreeNode(30,
                new TreeNode(12, new TreeNode(66), new TreeNode(9)),
                new TreeNode(-5, null, new TreeNode(66)));
        assertEquals(true, Practice.hasRepeatedValue(root));
    }

    @Test
    public void hasRepeatedValue_rootRepeatedDeep() {
        //         5
        //        / \
        //      28   -16
        //           /
        //          3
        //           \
        //            5
        TreeNode root = new TreeNode(5,
                new TreeNode(28),
                new TreeNode(-16,
                        new TreeNode(3, null, new TreeNode(5)),
                        null));
        assertEquals(true, Practice.hasRepeatedValue(root));
    }
}