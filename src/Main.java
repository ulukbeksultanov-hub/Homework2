
import java.util.*;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== MAIN MENU ===");
            System.out.println("1. Deque Practice");
            System.out.println("2. HashSet Practice");
            System.out.println("0. Exit");
            System.out.print("Choose: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> dequeMenu();
                case 2 -> hashSetMenu();
                case 0 -> {
                    System.out.println("Bye!");
                    return;
                }
                default -> System.out.println("Wrong choice.");
            }
        }
    }

    // --------------------  DEQUE MENU  --------------------
    static void dequeMenu() {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- DEQUE TASKS ---");
            System.out.println("11. Offer/Peek/Poll");
            System.out.println("12. Stack Behavior (push/pop)");
            System.out.println("13. Add First/Last");
            System.out.println("14. Offer First/Last return value");
            System.out.println("15. Peek variants");
            System.out.println("16. Poll variants");
            System.out.println("17. Remove First/Last occurrence");
            System.out.println("18. isEmpty & size");
            System.out.println("19. Clear deque");
            System.out.println("20. Palindrome check");
            System.out.println("21. Task scheduler");
            System.out.println("0. Back");
            System.out.print("Choose: ");

            int c = sc.nextInt();
            switch (c) {
                case 11 -> deque11();
                case 12 -> deque12();
                case 13 -> deque13();
                case 14 -> deque14();
                case 15 -> deque15();
                case 16 -> deque16();
                case 17 -> deque17();
                case 18 -> deque18();
                case 19 -> deque19();
                case 20 -> deque20();
                case 21 -> deque21();
                case 0 -> { return; }
                default -> System.out.println("Wrong choice.");
            }
        }
    }

    // ---------------- DEQUE TASKS IMPLEMENTATION -----------------

    static void deque11() {
        Deque<Integer> dq = new ArrayDeque<>();
        dq.offer(1);
        dq.offer(2);
        dq.offer(3);
        System.out.println("Deque: " + dq);
        System.out.println("Peek: " + dq.peek());
        System.out.println("Poll: " + dq.poll());
        System.out.println("Deque now: " + dq);
    }

    static void deque12() {
        Deque<String> stack = new ArrayDeque<>();
        stack.push("A");
        stack.push("B");
        stack.push("C");
        System.out.println("Stack: " + stack);
        System.out.println("Pop: " + stack.pop());
        System.out.println("After pop: " + stack);
    }

    static void deque13() {
        Deque<Integer> dq = new ArrayDeque<>();
        dq.addFirst(10);
        dq.addLast(20);
        dq.addFirst(5);
        System.out.println("Deque: " + dq);
    }

    static void deque14() {
        Deque<Integer> dq = new ArrayDeque<>();
        System.out.println("offerFirst on empty: " + dq.offerFirst(1));
        System.out.println("offerLast on empty: " + dq.offerLast(2));
        System.out.println("Deque: " + dq);
    }

    static void deque15() {
        Deque<Integer> dq = new ArrayDeque<>(List.of(1,2,3));
        System.out.println("peek(): " + dq.peek());
        System.out.println("peekFirst(): " + dq.peekFirst());
        System.out.println("peekLast(): " + dq.peekLast());
    }

    static void deque16() {
        Deque<Integer> dq = new ArrayDeque<>(List.of(1,2,3));
        System.out.println("poll(): " + dq.poll());
        System.out.println("pollFirst(): " + dq.pollFirst());
        System.out.println("pollLast(): " + dq.pollLast());
    }

    static void deque17() {Deque<String> dq = new ArrayDeque<>(List.of("a","b","c","b","a"));
        System.out.println("Before: " + dq);
        dq.removeFirstOccurrence("b");
        System.out.println("After removeFirstOccurrence: " + dq);
        dq.removeLastOccurrence("a");
        System.out.println("After removeLastOccurrence: " + dq);
    }

    static void deque18() {
        Deque<Integer> dq = new ArrayDeque<>();
        dq.add(1);
        dq.add(2);
        System.out.println("size=" + dq.size() + ", empty=" + dq.isEmpty());
        dq.remove();
        dq.remove();
        System.out.println("size=" + dq.size() + ", empty=" + dq.isEmpty());
    }

    static void deque19() {
        Deque<Integer> dq = new ArrayDeque<>(List.of(1,2,3));
        dq.clear();
        System.out.println("After clear, peek=" + dq.peek() + ", isEmpty=" + dq.isEmpty());
    }

    static void deque20() {
        String s = "level";
        Deque<Character> dq = new ArrayDeque<>();
        for (char c : s.toCharArray()) dq.addLast(c);

        boolean ok = true;
        while (dq.size() > 1) {
            if (!dq.pollFirst().equals(dq.pollLast())) {
                ok = false;
                break;
            }
        }
        System.out.println(s + " palindrome? " + ok);
    }

    static void deque21() {
        Deque<String> tasks = new ArrayDeque<>();
        addTask(tasks, "normal task", false);
        addTask(tasks, "important task", true);
        addTask(tasks, "another", false);

        System.out.println("Process: " + processTask(tasks));
        System.out.println("Queue now: " + tasks);
    }

    static void addTask(Deque<String> dq, String task, boolean high) {
        if (high) dq.addFirst(task);
        else dq.addLast(task);
    }

    static String processTask(Deque<String> dq) {
        return dq.pollFirst();
    }

    // --------------------  HASHSET MENU  --------------------
    static void hashSetMenu() {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- HASHSET TASKS ---");
            System.out.println("1. Unique integers");
            System.out.println("2. Check membership");
            System.out.println("3. Set size & emptiness");
            System.out.println("4. Remove elements");
            System.out.println("5. Bulk add (addAll)");
            System.out.println("6. Bulk remove (removeAll)");
            System.out.println("7. Retain common (retainAll)");
            System.out.println("8. Contains all");
            System.out.println("9. Deduplicate words");
            System.out.println("10. Case-insensitive words");
            System.out.println("0. Back");
            System.out.print("Choose: ");

            int c = sc.nextInt();
            switch (c) {
                case 1 -> hs1();
                case 2 -> hs2();
                case 3 -> hs3();
                case 4 -> hs4();
                case 5 -> hs5();
                case 6 -> hs6();
                case 7 -> hs7();
                case 8 -> hs8();
                case 9 -> hs9();
                case 10 -> hs10();
                case 0 -> { return; }
                default -> System.out.println("Wrong choice.");
            }
        }
    }

    // ----------------  HASHSET TASKS IMPLEMENTATION -----------------

    static void hs1() {
        List<Integer> list = List.of(1,2,2,3,4,4,5);
        Set<Integer> set = new HashSet<>(list);
        System.out.println("Unique: " + set);
    }

    static void hs2() {
        Set<String> allowed = Set.of("alice", "bob", "john");
        System.out.println("Is 'bob' allowed? " + allowed.contains("bob"));
    }

    static void hs3() {
        HashSet<Integer> hs = new HashSet<>();
        hs.add(5);
        hs.add(10);
        System.out.println("size=" + hs.size());
        hs.clear();
        System.out.println("after clear, isEmpty=" + hs.isEmpty());
    }

    static void hs4() {
        HashSet<String> set = new HashSet<>(List.of("A","B","C","D","E"));
        System.out.println("Remove C: " + set.remove("C"));System.out.println("After: " + set);
    }

    static void hs5() {
        HashSet<Integer> a = new HashSet<>(List.of(1,2,3));
        HashSet<Integer> b = new HashSet<>(List.of(4,5,6));
        a.addAll(b);
        System.out.println("After addAll: " + a);
    }

    static void hs6() {
        HashSet<Integer> a = new HashSet<>(List.of(1,2,3,4));
        HashSet<Integer> b = new HashSet<>(List.of(3,4));
        a.removeAll(b);
        System.out.println("After removeAll: " + a);
    }

    static void hs7() {
        HashSet<Integer> x = new HashSet<>(List.of(1,2,3));
        HashSet<Integer> y = new HashSet<>(List.of(2,3,4));
        x.retainAll(y);
        System.out.println("Common elements: " + x);
    }

    static void hs8() {
        Set<Integer> a = Set.of(1,2,3,4);
        Set<Integer> b = Set.of(2,3);
        System.out.println("A contains all from B? " + a.containsAll(b));
    }

    static void hs9() {
        String sentence = "apple banana apple orange banana";
        Set<String> uniq = new HashSet<>(Arrays.asList(sentence.split(" ")));
        System.out.println("Unique words: " + uniq);
    }

    static void hs10() {
        List<String> words = List.of("Apple","apple","APPLE","Banana","BANANA");
        Set<String> uniq = new HashSet<>();
        for (String w : words) uniq.add(w.toLowerCase());
        System.out.println("Case-insensitive unique: " + uniq);
    }
}