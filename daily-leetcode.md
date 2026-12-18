**12/18 - convert sorted array to binary search tree
**

import java.util.LinkedList;
import java.util.Queue;

class Solution {

    public TreeNode sortedArrayToBST(int[] nums) {

        int end = nums.length - 1;
        TreeNode root = new TreeNode(nums[end / 2]);

        Queue<TreeNode> nodes = new LinkedList<>();
        Queue<Integer> starts = new LinkedList<>();
        Queue<Integer> ends = new LinkedList<>();

        nodes.add(root);
        starts.add(0);
        ends.add(end);

        while (!nodes.isEmpty()) {

            TreeNode node = nodes.poll();
            int start = starts.poll();

            int last = ends.poll();
            int mid = (start + last) / 2;

            if (start <= mid - 1) {

                int leftMid = (start + mid - 1) / 2;
                node.left = new TreeNode(nums[leftMid]);
                nodes.add(node.left);
                starts.add(start);
                ends.add(mid - 1);

            }
            if (mid + 1 <= last) {

                int rightMid = (mid + 1 + last) / 2;
                node.right = new TreeNode(nums[rightMid]);
                nodes.add(node.right);
                starts.add(mid + 1);
                ends.add(last);
            }
        }

        return root;

    }
}


**12/17 - max depth of binary tree
**

class Solution {
    public int maxDepth(TreeNode root) {

        if (root == null) {
            return 0;
        }

        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        int depth = 0;

        while (!queue.isEmpty()) {
            
            int size = queue.size();

            for (int i = 0; i < size; i++) {
                TreeNode node = queue.poll();

                if (node.left != null) {
                    queue.add(node.left);
                }

                if (node.right != null) {
                    queue.add(node.right);
                }
            }

            depth++;
        }


        return depth;
        
    }
}

**12/16 - symmetric tree 
**

import java.util.LinkedList;
import java.util.Queue;

class Solution {
    public boolean isSymmetric(TreeNode root) {
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root.left);
        queue.add(root.right);

        while (!queue.isEmpty()) {
            TreeNode left = queue.poll();
            TreeNode right = queue.poll();

            if (left == null && right == null) {
                continue;
            }
            if (left == null || right == null) {
                return false;
            }
            if (left.val != right.val) {
                return false;
            }

            queue.add(left.left);
            queue.add(right.right);
            queue.add(left.right);
            queue.add(right.left);
        }
        return true;
    }
}


**12/15 - Merge sorted array
**

import java.util.Arrays;

class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {

        for (int i = 0; i < n; i++) {
            nums1[m + i] = nums2[i];
        }

        Arrays.sort(nums1);

    }

        
}

**12/14 - Remove duplicates from sorted list
**

class Solution {
    public ListNode deleteDuplicates(ListNode head) {

        ListNode current = head;

        while (current != null && current.next != null) {
            if (current.val == current.next.val) {
                current.next = current.next.next;
            } else {

                current = current.next;
                
            }
        }

        return head;
        
    }
}


**12/11 - Climbing stairs
**

class Solution {
    public int climbStairs(int n) {

        int[] ways = new int[n+2];
        ways[1] = 1;
        ways[2] = 2;

        for (int i = 3; i <= n; i++) {
            ways[i] = ways[i-1] + ways[i-2];
        
        }

        return ways[n];
    }

        
}

**12/10 - Sqrt(x)
**

class Solution {
public:
    int mySqrt(int x) {

        long i = 0;

        while ((i + 1) * (i + 1) <= x) {
            i++;

        }
        
        return (int) i;
        
    }
}


**12/9 - Plus one
**

class Solution {
    public int[] plusOne(int[] digits) {

        for (int i = digits.length - 1; i >= 0; i--) {

            if (digits[i] < 9) {

                digits[i]++;
                return digits;

            }

            digits[i] = 0;
        }
        int[] result = new int[digits.length + 1];

        result[0] = 1;

        return result;

        
    }
}

**12/8 - Length of last word
**

class Solution {
    public int lengthOfLastWord(String s) {

        String[] words = s.trim().split(" ");

        return words[words.length-1].length();
        
    }
}

**12/7 - Search insert position
**
class Solution {
    public int searchInsert(int[] nums, int target) {

        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {
    
            int mid = (left + right) / 2;

            if (nums[mid] == target) {
                return mid;
            } else if (nums[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        
        return left;
    }
        
}
