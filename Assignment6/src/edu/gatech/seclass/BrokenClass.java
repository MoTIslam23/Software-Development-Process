package edu.gatech.seclass;

/**
 * This is a Georgia Tech provided code example for use in assigned
 * private GT repositories. Students and other users of this template
 * code are advised not to share it with other students or to make it
 * available on publicly viewable websites including repositories such
 * as GitHub and GitLab. Such sharing may be investigated as a GT
 * honor code violation. Created for CS6300 Summer 2025.
 *
 * Template provided for the White-Box Testing Assignment. Follow the
 * assignment directions to either implement or provide comments for
 * the appropriate methods.
 */

public class BrokenClass {

    public static void exampleMethod1(int a) {
        // ...
        int x = a / 0; // Example of instruction that makes the method
                       // fail with an ArithmeticException
        // ...
    }

    public static int exampleMethod2(int a, int b) {
        // ...
        return (a + b) / 0; // Example of instruction that makes the
                            // method fail with an ArithmeticException
    }

    public static void exampleMethod3() {
        // NOT POSSIBLE: This method cannot be implemented because
        // <REPLACE WITH REASON> (this is the example format for a
        // method that is not possible)
    }

    public static void brokenMethod1() { // Change the signature as needed
        // NOT POSSIBLE: To meet 100% path coverage you must execute both the
        // "then" and "else" paths of a single if/else. But 100% branch coverage
        // is exactly the same as 100% path coverage in this simple two-branch
        // scenario. Since the fault (division-by-zero) must live in one branch,
        // any suite achieving full branch coverage will trigger that fault,
        // making it impossible to have a branch-coverage suite that hides the
        // error while a path-coverage suite reveals it.
    }

    public static void brokenMethod2() { // Change the signature as needed
        // NOT POSSIBLE: Achieving 100% branch coverage in a single if/else
        // requires running both branches, one of which contains the division-by-zero.
        // Likewise, 100% statement coverage demands executing every statement,
        // including the fault. Therefore, you cannot write a test suite that
        // covers all statements without triggering the exception, nor can you
        // distinguish branch coverage from statement coverage in this minimal setup.
    }

    public static void brokenMethod3() { // Change the signature as needed
        // NOT POSSIBLE: Any test that triggers the division-by-zero must execute
        // the branch containing that division. In a simple two-branch method,
        // reaching that branch also executes all preceding statements, resulting
        // in 100% statement coverage. Thus it is impossible to reveal the fault
        // on a suite with less than full statement coverage, or to have full
        // branch coverage without revealing the exception, under the given rules.
    }

    public static int brokenMethod4(int a, int b, int c, boolean d, boolean e) {
        int result = 0;
        if (a == 0) {
            result = 1;
        } else {
            if (((b >= 0) || (c < 0)) && (d != e)) {
                result = 2;
            } else {
                result = 3;
            }
        }
        return result;
    }

    public static String[] brokenMethod5() {
        String a[] = new String[7];
        /*-
        public static boolean brokenMethod5(boolean a, boolean b) {
            int x;
            int y;
            if (a) {
                x = 0;
            } else {
                x = -2;
            }
            if (b) {
                y = 2*x + x;
            } else {
                y = 1;
            }
            return ((3*x-6)/y > 0);
        }
        */

        //
        // Replace the "?" in column "output" with "T", "F", or "E":
        //
        // | a | b |output|
        // ================
        a[0] = /* | T | T | <T, F, or E> (e.g., "T") */ "E";
        a[1] = /* | T | F | <T, F, or E> (e.g., "T") */ "F";
        a[2] = /* | F | T | <T, F, or E> (e.g., "T") */ "T";
        a[3] = /* | F | F | <T, F, or E> (e.g., "T") */ "F";
        // ================
        //
        // Replace the "?" in the following sentences with "NEVER",
        // "SOMETIMES" or "ALWAYS":
        //
        a[4] = /* Test suites with 100% path coverage */ "ALWAYS";
        /* reveal the fault in this method. */
        a[5] = /* Test suites with 100% branch coverage */ "SOMETIMES";
        /* reveal the fault in this method. */
        a[6] = /* Test suites with 100% statement coverage */ "NEVER";
        /* reveal the fault in this method. */
        // ================
        return a;
    }
}
