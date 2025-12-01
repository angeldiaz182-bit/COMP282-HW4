
import java.util.*;

/** Class ListStack implements the interface StackInt as
 *  an adapter to the List. This implementation is functionally
 *  equivalent to that given in java.util.Stack except that the
 *  underlying List is not publicly exposed.
 *  @param <E> The type of the elements in the stack
 *
 */
public class ListStack<E> implements StackInt<E> {

    /**
     * The List containing the data
     */
    private final List<E> theData;
    private int capacity;

    /**
     * Construct an empty stack using an ArrayList as the
     * container.
     */
    public ListStack() {
        theData = new ArrayList<>();
    }

    /**
     * Push an object onto the stack.
     * postThe object is at the top of the stack.
     *
     * @param obj The object to be pushed
     * @return The object pushed
     */
    @Override
    public E push(E obj) {
        //if (size() >= capacity) {
          //  throw new IllegalStateException("Stack is full! Can not push anymore");
       // }
            theData.add(obj);
            return obj;
    }

    /**
     * Peek at the top object on the stack.
     *
     * @return The top object on the stack
     * @throws NoSuchElementException if the stack is empty
     */
    @Override
    public E peek() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        return theData.get(theData.size() - 1);
    }

    /**
     * Pop the top object off the stack.
     * postThe object at the top of the stack is removed.
     *
     * @return The top object, which is removed
     * @throws NoSuchElementException if the stack is empty
     */
    @Override
    public E pop() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        return theData.remove(theData.size() - 1);
    }

    /**
     * See whether the stack is empty.
     *
     * @return true if the stack is empty
     */
    @Override
    public boolean isEmpty() {
        return theData.isEmpty();
    }


    public int size() {
        return theData.size();
    }

    public E peekNextToTop() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        if (theData.size() == 1) {
            return null;
        }
        return theData.get(theData.size() - 2);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = theData.size() - 1; i >= 0; i--) { // Iterate from top to bottom
            sb.append(theData.get(i));
            if (i > 0) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    //helper method to fill a stack with characters from a string
    private static Deque<Character> fillStack(String inputString) {
        Deque<Character> charStack = new ArrayDeque<>();
        for (int i = 0; i < inputString.length(); i++) {
            charStack.push(inputString.charAt(i));
        }
        return charStack;
    }


    //helper method for LL4 to reverse the word typed in the string
    public static String buildReverse(String inpString) {
        Deque<Character> charStack = fillStack(inpString);
        var result = new StringBuilder();
        while (!charStack.isEmpty()) {
            result.append(charStack.pop());
        }
        return result.toString();
    }

    public E get(int index) {
        return theData.get(index);
    }

    //Helper method for LL5 to print the directory and prints it from bottom to top
    public static void printDirectory(ListStack<String> stack) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < stack.size(); i++) {
            sb.append(stack.get(i));
            if (i < stack.size() - 1) {
                sb.append("/ ");
            }
        }
        System.out.println(sb);
    }

    //Helper method to check for balanced parentheses
   public static boolean balancedParentheses(String s) {
       ListStack<String> stack = new ListStack<>();
       for (int i = 0; i < s.length(); i++) {
           if (s.charAt(i) == '(') {
               stack.push("(");
           } else if (s.charAt(i) == ')') {
               if (stack.isEmpty()) {
                   return false;
               }
               stack.pop();
           }
       }
       return stack.isEmpty();
   }




    //Helper method to check if a word is a palindrome
    public static boolean isPalindrome(String word) {
        //iterates through stack of characters and pushes into the stack
        ListStack<Character> stack = new ListStack<>();
        for (int i = 0; i < word.length(); i++) {
            stack.push(word.charAt(i));
        }
        // when it pops the char if it is not equal to the character at the index that means it is not a palindrome so false
        for (int i = 0; i < word.length(); i++) {
            if (stack.pop() != word.charAt(i)) {
                return false;
            }
        }
            return true;
        }
    public ListStack(int capacity) {
        this.theData = new ArrayList<>(capacity);
        }
        }











