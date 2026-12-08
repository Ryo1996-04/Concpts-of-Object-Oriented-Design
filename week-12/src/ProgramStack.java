/** Program stack: ordinary (non-recursive) methods calling each other, and the real JVM stack at the deepest point. */
public class ProgramStack {

    public static void main(String[] args) {
        System.out.println("main: start");
        int result = methodA(5);
        System.out.println("main: back from methodA, result = " + result);
        System.out.println("main: end");
    }

    static int methodA(int a) {
        System.out.println("  methodA(" + a + "): start, calls methodB");
        int b = methodB(a + 1);
        System.out.println("  methodA: back from methodB, b = " + b);
        return b * 2;
    }

    static int methodB(int x) {
        System.out.println("    methodB(" + x + "): start, calls methodC");
        int c = methodC(x);
        System.out.println("    methodB: back from methodC, c = " + c);
        return c + 1;
    }

    static int methodC(int y) {
        System.out.println("      methodC(" + y + "): deepest point, real stack (top first):");
        for (StackTraceElement frame : Thread.currentThread().getStackTrace()) {
            if (frame.getClassName().equals("ProgramStack")) {
                System.out.println("        " + frame.getMethodName() + "  (line " + frame.getLineNumber() + ")");
            }
        }
        System.out.println("      methodC: return " + (y * 10));
        return y * 10;
    }
}
