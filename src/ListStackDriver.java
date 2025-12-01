import java.util.Stack;

//ListStackDriver.java
// Starter file for the Stack portion of the Data Structures assignment.
// DO NOT change the class name or the signature of main().
// Implement ONLY the method for your assigned task (e.g., runS4_ReverseWord).

public class ListStackDriver {

    public static void main(String[] args) {
        // TODO: Uncomment EXACTLY ONE of the following lines,
        // then implement that method below.

        runS1_BrowserBackButton();
        //runS2_TextEditorUndo();
        //runS3_BalancedParentheses();
        //runS4_ReverseWord();
        //runS5_DirectoryNavigation();
        //runS6_CalculatorHistory();
        //runS7_PalindromeChecker();
        //runS8_FunctionCallStack();
        //runS9_StackOfPlates();
    }

    // S1 – Browser Back Button
    private static void runS1_BrowserBackButton() {
        // TODO: Implement task S1 here.
        ListStack<String> browser = new ListStack<String>();
      //I visit three different websites
        browser.push("Youtube");
        browser.push("Gmail");
        browser.push("Canvas");
        //Lets say I press the back button now so im back on Gmail
        browser.pop();
        //now show the page im on right now and the history
        System.out.println("Current browser " +browser.peek());
        System.out.println("History " + browser);



    }

    // S2 – Undo in a Text Editor
    private static void runS2_TextEditorUndo() {
        // TODO: Implement task S2 here.
        ListStack<String> text = new ListStack<String>();
        // I am going to push 4 diffrent text documents
        text.push("T1");
        text.push("T2");
        text.push("T3");
        text.push("T4");
        //Now im going to undo the two last changes made to the text then print out the stack
        text.pop();
        text.pop();
        System.out.println("Current text " +text);
    }

    // S3 – Checking Balanced Parentheses
    private static void runS3_BalancedParentheses() {
        // TODO: Implement task S3 here.
        //First im going to check this string if it has balanced parentheses it should be true
        String test1 = "(4 + 3)";
        boolean result = ListStack.balancedParentheses(test1);
        System.out.println(result);
        //Now time to check if this new string is balanced which it shouldnt be so it should be false
        String test2 = "((6+3)";
        boolean result2 = ListStack.balancedParentheses(test2);
        System.out.println(result2);




    }

    // S4 – Reversing a Word Using a Stack
    private static void runS4_ReverseWord() {
        // TODO: Implement task S4 here.
        //Lets say I want to reverse the word Hello
        String word = "Hello";
        String reversed = ListStack.buildReverse(word);
        System.out.println(reversed);

    }

    // S5 – Directory Navigation (cd / cd ..)
    private static void runS5_DirectoryNavigation() {
        // TODO: Implement task S5 here.
        ListStack<String> directory = new ListStack<>();
        //I put three folders into the stack
        directory.push("Users");
        directory.push("Angel");
        directory.push("Desktop");
        //print the directory path next
        ListStack.printDirectory(directory);
        //Use the pop method to go back one
        directory.pop();
     ListStack.printDirectory(directory);
    }

    // S6 – History of Calculator Operations
    private static void runS6_CalculatorHistory() {
        // TODO: Implement task S6 here.
        ListStack<String> history = new ListStack<>();
        //Im going to add three calculator operations into the stack
        history.push("5 + 3 = 8");
        history.push("2 * 2 = 4");
        history.push("4 - 1 = 3");
        //now im going to undo the last operation from the stack
        history.pop();
        System.out.println("Current history " + history);
    }

    // S7 – Palindrome Checker
    private static void runS7_PalindromeChecker() {
        // TODO: Implement task S7 here.
        // Going to test the word kayak to see if it is palindrome
        String word = "kayak";
        System.out.println("Current word: " + word);
        //stores true or false into result
        boolean result = ListStack.isPalindrome(word);
        //prints out true if it is a palindrome or false if not
        System.out.println(result);
        //now lets check for a non palindrome word
        String word2 = "Hello";
        System.out.println("Current word: " + word2);
        boolean result2 = ListStack.isPalindrome(word2);
        //Since hello is not a palindrome it should print out false
        System.out.println(result2);



    }

    // S8 – Function Call Stack Simulator
    private static void runS8_FunctionCallStack() {
        // TODO: Implement task S8 here.
        ListStack<String> callStack = new ListStack<>();
        callStack.push("S1");
        System.out.println("Called S1: " + callStack);
        callStack.push("S2");
        System.out.println("Called S2: " + callStack);
        callStack.push("S3");
        System.out.println("Called S3: " + callStack);
        callStack.pop();
        System.out.println("Returning S3: " + callStack);

    }

    // S9 – Stack of Plates (Capacity-Limited Stack)
    private static void runS9_StackOfPlates() {
        // TODO: Implement task S9 here.
        //Have a capacity of 4 into the stack
        ListStack<String> plates = new ListStack<>(4);
        try{
        plates.push("S1");
        plates.push("S2");
        plates.push("S3");
        plates.push("S4");
        //Now lets try to add another object onto the stack which it shouldnt let us
        plates.push("S5");
    } catch(IllegalStateException e) {
            System.out.println(e.getMessage());
        }
    }
}
