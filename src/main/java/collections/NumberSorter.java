
package collections;

import java.util.Stack;

public class NumberSorter {

    public void sort(int[] numbers, boolean ascending) {

        Stack<Integer> inputStack = new Stack<>();
        Stack<Integer> sortedStack = new Stack<>();

        for (int number : numbers) {
            inputStack.push(number);
        }

        while (!inputStack.isEmpty()) {

            int current = inputStack.pop();

            while (!sortedStack.isEmpty()) {

                if (ascending && sortedStack.peek() > current) {
                    inputStack.push(sortedStack.pop());
                }
                else if (!ascending && sortedStack.peek() < current) {
                    inputStack.push(sortedStack.pop());
                }
                else {
                    break;
                }
            }

            sortedStack.push(current);
        }

        // Transfer elements to reverse the stack
        Stack<Integer> resultStack = new Stack<>();

        while (!sortedStack.isEmpty()) {
            resultStack.push(sortedStack.pop());
        }

        System.out.print("Sorted:");

        while (!resultStack.isEmpty()) {
            System.out.print(" " + resultStack.pop());
        }

        System.out.println();
    }
}
