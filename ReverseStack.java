package ex1;

import unit4.collectionsLib.Stack;

//---------------------------------------------------------------
// Reverse stack creator
// Developer: עידן דרור
// Description: Returns a NEW stack that is a reversed copy of the
// original stack, without changing the original.
//---------------------------------------------------------------

public class ReverseStack {

    public static Stack<Integer> reverse(Stack<Integer> original) {
        Stack<Integer> temp = new Stack<>();
        Stack<Integer> reversed = new Stack<>();

        // Move all elements from original to temp
        while (!original.isEmpty()) {
            temp.push(original.pop());
        }

        // Move back to original + build reversed
        while (!temp.isEmpty()) {
            int x = temp.pop();
            original.push(x);   // restore original
            reversed.push(x);   // build reversed
        }

        return reversed;
    }

    public static void printStack(Stack<Integer> s) {
        Stack<Integer> temp = new Stack<>();
        System.out.print("[");
        boolean first = true;

        while (!s.isEmpty()) {
            int x = s.pop();
            temp.push(x);
            if (!first) System.out.print(", ");
            System.out.print(x);
            first = false;
        }
        System.out.println("]");

        while (!temp.isEmpty()) {
            s.push(temp.pop());
        }
    }

    public static void main(String[] args) {

        Stack<Integer> s = new Stack<>();
        for (int x : new int[]{3, 7, 1, 9, 5}) {
            s.push(x);
        }

        System.out.print("Original: ");
        printStack(s);

        Stack<Integer> r = reverse(s);

        System.out.print("Reversed: ");
        printStack(r);

        System.out.print("Original after reverse: ");
        printStack(s);
    }
}

/*
סיבוכיות זמן:
הפעולה עוברת פעמיים על כל איברי המחסנית — פעם אחת לצורך ריקון לתוך 
temp
ופעם נוספת לצורך שחזור המקור ובניית המחסנית ההפוכה
לכן סיבוכיות הזמן היא 
O(n)

סיבוכיות מקום:
הפעולה משתמשת במחסנית עזר 
temp 
ובמחסנית חדשה 
reversed 
ששתיהן יכולות להכיל עד 
n 
איברים
לכן סיבוכיות המקום היא 
O(n)


*/


