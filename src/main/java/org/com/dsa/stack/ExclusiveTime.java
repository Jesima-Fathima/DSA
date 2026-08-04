package org.com.dsa.stack;

import java.util.List;
import java.util.Stack;

public class ExclusiveTime {
    public int[] exclusiveTime(int n, List<String> logs) {

        int[] result = new int[n];

        Stack<Integer> stack = new Stack<>();

        int prevTime = 0;

        for (String log : logs) {

            String[] parts = log.split(":");

            int id = Integer.parseInt(parts[0]);
            String type = parts[1];
            int time = Integer.parseInt(parts[2]);

            // Add execution time to current running function
            if (!stack.isEmpty()) {
                result[stack.peek()] += time - prevTime;
            }

            if (type.equals("start")) {

                stack.push(id);
                prevTime = time;

            } else {

                // end is inclusive
                result[stack.pop()] += 1;

                prevTime = time + 1;
            }
        }

        return result;
    }
}

