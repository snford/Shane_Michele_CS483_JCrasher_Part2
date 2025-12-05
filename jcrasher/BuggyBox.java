import java.util.*;

public class BuggyBox {

    // ========= 1) Numbers =========

    /** BUG: divide by zero when n is even (den becomes n - (n%2) => n for even, 0 for 0) */
    public static int evenQuotient(int a, int n) {
        int den = n - (n % 2);   // n=0 => 0; n=2 => 2 (ok), but still easy to explode with randoms
        return a / den;          // ArithmeticException if den==0
    }

    /** BUG: "safeAvg" isn't safe: overflows int and throws on empty */
    public static int safeAvg(int[] xs) {
        if (xs == null || xs.length == 0) throw new IllegalArgumentException("empty");
        int s = 0;
        for (int v : xs) s += v;         // overflow possible
        return s / xs.length;            // truncation ok; overflow is the bug
    }

    /** BUG: gcd returns negative when inputs negative (not normalized) */
    public static int gcd(int a, int b) {
        while (b != 0) {
            int t = a % b;
            a = b;
            b = t;
        }
        return a; // might be negative
    }

    // ========= 2) Arrays & Collections =========

    /** BUG: copyRange treats end as inclusive, but uses Arrays.copyOfRange semantics mentally */
    public static int[] copyRange(int[] a, int start, int endInclusive) {
        if (a == null) throw new IllegalArgumentException("null");
        if (start < 0 || endInclusive < start) throw new IllegalArgumentException("range");
        int len = endInclusive - start + 1;
        int[] out = new int[len];
        System.arraycopy(a, start, out, 0, len); // AIOOBE if endInclusive == a.length
        return out;
    }

    /** BUG: sums list, NPE if list or element is null */
    public static int sumList(List<Integer> xs) {
        int s = 0;
        for (Integer v : xs) s += v; // NPE if xs==null or v==null
        return s;
    }

    /** BUG: in-place reverse with wrong index (off-by-one) */
    public static void badReverse(int[] a) {
        if (a == null) return;
        for (int i = 0; i < a.length / 2; i++) {
            int j = a.length - i;     // BUG: should be a.length - 1 - i
            int tmp = a[i];
            a[i] = a[j];              // AIOOBE when i==0 (j==a.length)
            a[j] = tmp;
        }
    }

    // ========= 3) Strings & Parsing =========

    /** BUG: naive RLE expand: throws on missing count / zero / huge numbers */
    public static String expandRLE(String s) {
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < s.length();) {
            char ch = s.charAt(i++);
            StringBuilder num = new StringBuilder();
            while (i < s.length() && Character.isDigit(s.charAt(i))) {
                num.append(s.charAt(i++));
            }
            int n = Integer.parseInt(num.toString());   // NumberFormatException if absent
            if (n == 0) throw new IllegalArgumentException("zero not allowed"); // arbitrary
            out.append(String.valueOf(ch).repeat(n));   // can blow memory on big n
        }
        return out.toString();
    }

    /** BUG: converts tokens to ints; crashes on non-digits or null input */
    public static int[] parseCSV(String csv) {
        String[] parts = csv.split(",");    // NPE if csv==null
        int[] out = new int[parts.length];
        for (int i = 0; i < parts.length; i++) {
            out[i] = Integer.parseInt(parts[i].trim()); // NumberFormatException likely
        }
        return out;
    }

    // ========= 4) Stateful (reinit-tickler) =========

    private static final Map<String,Integer> bag = new HashMap<>();

    /** BUG: NPE when key is null; state persists across tests unless runner reinitializes */
    public static int bump(String key) {
        bag.put(key, bag.getOrDefault(key, 0) + 1); // NPE if key==null
        return bag.get(key);
    }

    /** Exposes size of sticky map; helps detect lack of reset between tests */
    public static int stickySize() { return bag.size(); }

    // ========= 5) Tiny graphy bits (recursion pitfalls) =========

    public static class Node {
        public int v;
        public List<Node> kids = new ArrayList<>();
        public Node(int v) { this.v = v; }
        public void add(Node n) { kids.add(n); }
    }

    /** BUG: no cycle guard => infinite recursion if graph has a cycle */
    public static int sumTree(Node root) {
        if (root == null) throw new IllegalArgumentException("null");
        int s = root.v;
        for (Node k : root.kids) s += sumTree(k);
        return s;
    }
}

