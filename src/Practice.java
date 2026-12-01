import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.Map;

public class Practice {

    /**
     * Returns a set containing every value held in the tree.
     *
     * Example:
     *            12
     *           /  \
     *         -7    30
     *         / \     \
     *        4   12    -7
     * returns {12, -7, 30, 4}
     *
     * @param root the root of a binary tree of integers; may be null
     * @return a set of all the values in the tree (in any order),
     *         or an empty set if root is null
     */
    public static Set<Integer> allValues(TreeNode root) {
        if (root == null) return new HashSet<>();

        Set<Integer> values = new HashSet<>();
        helperDFS_AV(root, values);
        return values;
    }

    public static void helperDFS_AV(TreeNode current, Set<Integer> result) {
        if (current == null) return;

        helperDFS_AV(current.left, result);
        helperDFS_AV(current.right, result);
        result.add(current.data);
    }

    /**
     * Returns a set containing the values of every node in the tree that
     * has exactly one child (a left child or a right child, but not both).
     *
     * Example:
     *            18
     *           /  \
     *          5    40
     *         /    /  \
     *       -9    11   2
     *               \
     *                26
     * returns {5, 11}
     * (18 and 40 have two children; -9, 26 and 2 have none)
     *
     * @param root the root of a binary tree of integers; may be null
     * @return a set of the values of all one-child nodes (in any order),
     *         or an empty set if there are none or root is null
     */
    public static Set<Integer> oneChildValues(TreeNode root) {
        // LEFT OR RIGHT, ONE CHILD
        if (root == null) return new HashSet<>();
        Set<Integer> values = new HashSet<>();
        helperDFS_OCV(root, values);
        return values;
    }

    private static void helperDFS_OCV(TreeNode current, Set<Integer> result) {
        if (current == null) return;

        helperDFS_OCV(current.left, result);
        helperDFS_OCV(current.right, result);

        if (current.left != null && current.right == null) {
            result.add(current.data);
        }
        
        if (current.left == null && current.right != null) {
            result.add(current.data);
        }
    }

    /**
     * Returns how many different even values are held in the tree.
     * An even value that appears more than once is only counted once.
     * Zero and negative numbers can be even.
     *
     * Example:
     *             8
     *           /   \
     *         -2     15
     *         / \      \
     *        8   3      -2
     *                   /
     *                  6
     * returns 3 (the unique even values are 8, -2 and 6)
     *
     * @param root the root of a binary tree of integers; may be null
     * @return the number of unique even values in the tree,
     *         or 0 if there are none or root is null
     */
    public static int countUniqueEvens(TreeNode root) {
        if (root == null) return 0;

        int count = 0;
        Set<Integer> setOfNums = new HashSet<>();
        setOfNums = helperDFS_CUE(root, setOfNums);

        for (int number : setOfNums) {
            if (number % 2 == 0) {
                count++;
            }
        }

        return count;
    }

    private static Set<Integer> helperDFS_CUE(TreeNode current, Set<Integer> setOfNums) {
        if (current == null) return new HashSet<>();

        helperDFS_CUE(current.left, setOfNums);
        helperDFS_CUE(current.right, setOfNums);
        setOfNums.add(current.data);

        return setOfNums;
    }

    /**
     * Returns whether any value appears in more than one node of the tree.
     * The repeated nodes can be anywhere in the tree; they do not have to
     * be next to each other.
     *
     * Example:
     *           10
     *          /  \
     *        -4    23
     *        / \     \
     *       7   15    7
     * returns true (7 appears twice)
     *
     * @param root the root of a binary tree of integers; may be null
     * @return true if some value appears more than once in the tree,
     *         false otherwise (including when root is null)
     */
    public static boolean hasRepeatedValue(TreeNode root) {
        if (root == null) return false;

        Map<Integer,Integer> numFrequency = new HashMap<>();
        helperDFS_HRV(root, numFrequency);

        for (int num : numFrequency.keySet()) {
            if (numFrequency.get(num) > 1) {
                return true;
            }
        }

        return false;
    }

    private static void helperDFS_HRV(TreeNode current, Map<Integer,Integer> numFrequency) {
        if (current == null) return;

        helperDFS_HRV(current.left, numFrequency);
        helperDFS_HRV(current.right, numFrequency);

        if (numFrequency.get(current.data) == null) {
            numFrequency.put(current.data, 1);
        } else {
            numFrequency.put(current.data, numFrequency.get(current.data) + 1);    
        }
    }
}