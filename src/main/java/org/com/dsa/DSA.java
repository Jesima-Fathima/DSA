package org.com.dsa;

import java.util.Arrays;
import java.util.List;

import org.com.dsa.arrays.GroupAnagram;
import org.com.dsa.arrays.IndexOfFirstOccurence;
import org.com.dsa.arrays.MoveZeros;
import org.com.dsa.arrays.dfs.EscapeWays;
import org.com.dsa.arrays.slidingwindow.LongestSubString;
import org.com.dsa.arrays.sorting.SetMismatch;
import org.com.dsa.arrays.sorting.SmallerNumberthanCurrent;
import org.com.dsa.hashmap.TwoSum;
import org.com.dsa.linkedList.IsPalindrome;
import org.com.dsa.linkedList.LinkedListCycle;
import org.com.dsa.linkedList.Node;
import org.com.dsa.linkedList.RemoveNthNodeFromEndOfList;
import org.com.dsa.linkedList.ReverseLinkedList;
import org.com.dsa.stack.DailyTemperatures;
import org.com.dsa.stack.ExclusiveTime;
import org.com.dsa.stack.SlidingWindowMaximum;
import org.com.dsa.stack.monotonic_stack.NextGreaterElement2;

public class DSA {

    public static void main(String[] args) {
        runHashMapDemos();
        runArrayDemos();
        runLinkedListDemos();
        runStackDemos();
        runEscapeDemo();
    }

    private static void runHashMapDemos() {
        printSection("HashMap demos");
        TwoSum twoSum = new TwoSum();
        System.out.println("Two Sum: " + Arrays.toString(twoSum.twoSum(new int[]{3, 2, 4}, 6)));
    }

    private static void runArrayDemos() {
        printSection("Array demos");

        MoveZeros moveZeros = new MoveZeros();
        int[] moveZeroNums = {1, 0, 0, 3, 12};
        moveZeros.moveZeroesTwoPointer(moveZeroNums);
        System.out.println("Move Zeroes: " + Arrays.toString(moveZeroNums));

        IndexOfFirstOccurence indexOfFirstOccurence = new IndexOfFirstOccurence();
        String haystack = "hello";
        String needle = "ll";
        System.out.println("First Occurrence: " + indexOfFirstOccurence.strStr(haystack, needle));

        GroupAnagram groupAnagram = new GroupAnagram();
        String[] anagramWords = {"eat", "tea", "tan", "ate", "nat", "bat"};
        System.out.println("Group Anagrams: " + groupAnagram.groupAnagramsChatgpt(anagramWords));

        LongestSubString longestSubString = new LongestSubString();
        String longestInput = "abcabdacbb";
        System.out.println("Longest Substring: " + longestSubString.lengthOfLongestSubstring(longestInput));

        SetMismatch setMismatch = new SetMismatch();
        int[] mismatchNumbers = {2, 3, 2};
        System.out.println("Set Mismatch: " + Arrays.toString(setMismatch.findErrorNums(mismatchNumbers)));

        SmallerNumberthanCurrent smallerNumberthanCurrent = new SmallerNumberthanCurrent();
        int[] smallerNumbers = {5, 4, 4, 2, 3, 1, 2};
        System.out.println("Smaller Numbers: " + Arrays.toString(smallerNumberthanCurrent.smallerNumbersThanCurrent(smallerNumbers)));
    }

    private static void runLinkedListDemos() {
        printSection("LinkedList demos");

        Node head = buildList(1, 2, 3, 2, 1);
        ReverseLinkedList reverseLinkedList = new ReverseLinkedList();
        Node reversedHead = reverseLinkedList.reverseListRecursive(head);
        System.out.print("Reversed Linked List: ");
        printList(reversedHead);

        LinkedListCycle linkedListCycle = new LinkedListCycle();
        System.out.println("Has cycle (HashSet): " + linkedListCycle.hasCycleSet(head));
        System.out.println("Has cycle (Floyd): " + linkedListCycle.hasCyclesFloyds(head));

        RemoveNthNodeFromEndOfList removeNthNodeFromEndOfList = new RemoveNthNodeFromEndOfList();
        Node updatedHead = removeNthNodeFromEndOfList.removeNthNode(buildList(1, 2, 3, 4, 5), 2);
        System.out.print("Remove Nth from end: ");
        printList(updatedHead);

        IsPalindrome isPalindrome = new IsPalindrome();
        System.out.println("Palindrome linked list: " + isPalindrome.isPalindrome(buildList(1, 2, 3, 2, 1)));
    }

    private static void runStackDemos() {
        printSection("Stack demos");

        DailyTemperatures dailyTemperatures = new DailyTemperatures();
        int[] temperatures = {73, 74, 75, 71, 69, 72, 76, 73};
        System.out.println("Daily Temperatures: " + Arrays.toString(dailyTemperatures.dailyTemperaturesMonotonic(temperatures)));

        SlidingWindowMaximum slidingWindowMaximum = new SlidingWindowMaximum();
        int[] slidingNumbers = {1, 3, -1, -3, 5, 3, 6, 7};
        System.out.println("Sliding Window Maximum: " + Arrays.toString(slidingWindowMaximum.maxSlidingWindow(slidingNumbers, 3)));

        NextGreaterElement2 nextGreaterElement2 = new NextGreaterElement2();
        int[] nextGreaterNumbers = {1, 2, 1};
        System.out.println("Next Greater Element 2: " + Arrays.toString(nextGreaterElement2.nextGreaterElements(nextGreaterNumbers)));

        ExclusiveTime exclusiveTime = new ExclusiveTime();
        List<String> logs = Arrays.asList("0:start:0", "0:start:2", "0:end:5", "0:start:6", "0:end:6", "0:end:7");
        System.out.println("Exclusive Time: " + Arrays.toString(exclusiveTime.exclusiveTime(1, logs)));
    }

    private static void runEscapeDemo() {
        printSection("Escape ways demo");
        List<List<Integer>> grid = Arrays.asList(
                Arrays.asList(0, 0, 0),
                Arrays.asList(0, 1, 0),
                Arrays.asList(0, 0, 0)
        );
        System.out.println("Escape Ways: " + EscapeWays.EscapeWaysNaive(3, grid));
    }

    private static void printSection(String title) {
        System.out.println();
        System.out.println("== " + title + " ==");
    }

    private static Node buildList(int... values) {
        if (values.length == 0) {
            return null;
        }

        Node head = new Node(values[0]);
        Node current = head;

        for (int i = 1; i < values.length; i++) {
            current.next = new Node(values[i]);
            current = current.next;
        }

        return head;
    }

    private static void printList(Node head) {
        StringBuilder builder = new StringBuilder();
        Node current = head;

        while (current != null) {
            if (builder.length() > 0) {
                builder.append(" -> ");
            }
            builder.append(current.val);
            current = current.next;
        }

        System.out.println(builder.toString());
    }
}
