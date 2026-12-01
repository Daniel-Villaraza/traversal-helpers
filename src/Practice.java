import java.util.HashSet;
import java.util.Set;
import java.util.Map;
import java.util.HashMap;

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

        result.add(current.data);
        helperDFS_AV(current.left, result);
        helperDFS_AV(current.right, result);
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
        if (current.left != null && current.right == null) {
            result.add(current.data);
        }
        
        if (current.left == null && current.right != null) {
            result.add(current.data);
        }

        helperDFS_OCV(current.left, result);
        helperDFS_OCV(current.right, result);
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
        Map<Integer, Integer> numFrequencies = new HashMap<>();
        return helperDFS_CUE(root, count, numFrequencies);
    }

    private static int helperDFS_CUE(TreeNode current, int count, Map<Integer, Integer> numFrequencies) {
        if (current == null) return 0;

        // count the number of times a number has appeared in the tree
        if (numFrequencies.get(current.data) == null) {
            numFrequencies.put(current.data, 1);
        } else {
            numFrequencies.put(current.data, numFrequencies.get(current.data) + 1);
        }

        // if a number appeared more than once, return 0 (don't add to the count)
        if (numFrequencies.get(current.data) > 1) {
            return 0;
        }

        // if a number is odd, return 0 (don't add to the count)
        if (current.data % 2 != 0) {
            return 0;
        }

        return helperDFS_CUE(current.left, count, numFrequencies) + helperDFS_CUE(current.right, count, numFrequencies) + 1;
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
        return false;
    }
}