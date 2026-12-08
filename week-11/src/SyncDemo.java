import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

/**
 * Whiteboard 2026-11-24 (p.10): why Vector is "synchronized".
 * Two threads change the same data at the same time.
 * Without synchronization some changes get lost; with it, one thread waits for the other.
 */
public class SyncDemo {

    static class Account {
        private int balance = 100;

        // Not synchronized: two threads can both read 100 before either one writes
        boolean withdrawUnsafe(int amount) {
            if (balance >= amount) {          // 1. read
                pause();                      //    (gives the other thread a chance to run)
                balance -= amount;            // 2. write
                return true;
            }
            return false;
        }

        // synchronized: only one thread at a time can be inside this method
        synchronized boolean withdrawSafe(int amount) {
            if (balance >= amount) {
                pause();
                balance -= amount;
                return true;
            }
            return false;
        }

        int getBalance() {
            return balance;
        }
    }

    public static void main(String[] args) throws InterruptedException {
        // 1. The whiteboard box: balance 100, two people withdraw 100 at the same time
        Account unsafe = new Account();
        Thread a = new Thread(() -> System.out.println("  A unsafe withdraw 100: " + unsafe.withdrawUnsafe(100)));
        Thread b = new Thread(() -> System.out.println("  B unsafe withdraw 100: " + unsafe.withdrawUnsafe(100)));
        System.out.println("not synchronized:");
        a.start(); b.start(); a.join(); b.join();
        System.out.println("  balance = " + unsafe.getBalance());

        Account safe = new Account();
        Thread c = new Thread(() -> System.out.println("  A safe withdraw 100: " + safe.withdrawSafe(100)));
        Thread d = new Thread(() -> System.out.println("  B safe withdraw 100: " + safe.withdrawSafe(100)));
        System.out.println("synchronized:");
        c.start(); d.start(); c.join(); d.join();
        System.out.println("  balance = " + safe.getBalance());

        // 2. Same idea with lists: two threads each add 100,000 numbers
        System.out.println("\ntwo threads x 100000 adds (expected 200000):");
        System.out.println("  ArrayList size = " + addFromTwoThreads(new ArrayList<>()));
        System.out.println("  Vector    size = " + addFromTwoThreads(new Vector<>()));
    }

    private static String addFromTwoThreads(List<Integer> list) throws InterruptedException {
        String[] error = { null };
        Runnable job = () -> {
            try {
                for (int i = 0; i < 100_000; i++) {
                    list.add(i);
                }
            } catch (RuntimeException e) {
                error[0] = e.getClass().getSimpleName();
            }
        };
        Thread t1 = new Thread(job);
        Thread t2 = new Thread(job);
        t1.start(); t2.start(); t1.join(); t2.join();
        return list.size() + (error[0] == null ? "" : "  (and " + error[0] + ")");
    }

    private static void pause() {
        try {
            Thread.sleep(50);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
