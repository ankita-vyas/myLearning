import java.util.Stack;

class ListNode {
    int val;
    ListNode next;

    ListNode(int val) {
        this.val = val;
    }
}

public class PalindromeLinkedList {

    public static boolean isPalindrome(ListNode head) {

        Stack<Integer> stack = new Stack<>();

        ListNode slow = head;
        ListNode fast = head;

        // Step 1: push first half into stack
        while (fast != null && fast.next != null) {
            stack.push(slow.val);
            slow = slow.next;
            fast = fast.next.next;
        }

        // Step 2: skip middle element (for odd length)
        if (fast != null) {
            slow = slow.next;
        }

        // Step 3: compare second half with stack
        while (slow != null) {
            if (stack.pop() != slow.val) {
                return false;
            }
            slow = slow.next;
        }

        return true;
    }
}