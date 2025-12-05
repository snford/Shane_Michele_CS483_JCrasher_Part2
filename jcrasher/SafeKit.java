import java.util.*;

/**
 * SafeKit: small set of robust utilities designed to be exception-free
 * under arbitrary/random inputs (nulls, zeros, odd ranges, huge values).
 */
public class SafeKit {

    // ---------- Numbers ----------

    /** Safe integer divide (no ArithmeticException). */
    public static int divideSafe(int a, int b) {
        if (b == 0) return 0;             // policy: define a/b=0 when b==0
        // Avoid MIN_VALUE / -1 overflow by doing long math
        long res = ((long) a) / ((long) b);
        if (res > Integer.MAX_VALUE) return Integer.MAX_VALUE;
        if (res < Integer.MIN_VALUE) return Integer.MIN_VALUE;
        return (int) res;
    }

    /** Non-negative GCD; handles any ints (including both zero). */
    public static int gcdNonNegative(int a, int b) {
        long x = Math.abs((long) a);
        long y = Math.abs((long) b);
        if (x == 0 && y == 0) return 0;
        while (y != 0) {
            long t = x % y;
            x = y;
            y = t;
        }
        // fits in int because inputs were ints
        return (int) x;
    }

    /** Average that avoids overflow and weird empty/null cases. */
    public static int avgSafe(int[] xs) {
        if (xs == null || xs.length == 0) return 0;
        long sum = 0;
        for (int v : xs) sum += v;
        long res = sum / xs.length;
        if (res > Integer.MAX_VALUE) return Integer.MAX_VALUE;
        if (res < Integer.MIN_VALUE) return Integer.MIN_VALUE;
        return (int) res;
    }

    // ---------- Arrays & Collections ----------

    /** Doubles each element; null -> empty array. */
    public static int[] doubleArraySafe(int[] nums) {
        if (nums == null || nums.length == 0) return new int[0];
        int[] out = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            long v = (long) nums[i] * 2L;
            if (v > Integer.MAX_VALUE) out[i] = Integer.MAX_VALUE;
            else if (v < Integer.MIN_VALUE) out[i] = Integer.MIN_VALUE;
            else out[i] = (int) v;
        }
        return out;
    }

    /**
     * Copy range using inclusive end, but clamps to bounds so it never throws.
     * If start > end after clamping: returns empty array.
     */
    public static int[] copyRangeSafe(int[] a, int start, int endInclusive) {
        if (a == null || a.length == 0) return new int[0];
        int lo = Math.max(0, Math.min(start, a.length - 1));
        int hi = Math.max(0, Math.min(endInclusive, a.length - 1));
        if (hi < lo) return new int[0];
        int len = hi - lo + 1;
        int[] out = new int[len];
        System.arraycopy(a, lo, out, 0, len);
        return out;
    }

    /** Sum list of Integers; treats null list/entries as 0. */
    public static int sumListSafe(List<Integer> xs) {
        if (xs == null || xs.isEmpty()) return 0;
        long s = 0;
        for (Integer v : xs) s += (v == null ? 0 : v);
        if (s > Integer.MAX_VALUE) return Integer.MAX_VALUE;
        if (s < Integer.MIN_VALUE) return Integer.MIN_VALUE;
        return (int) s;
    }

    /** In-place reverse with full bounds safety; null -> no-op. */
    public static void reverseSafe(int[] a) {
        if (a == null) return;
        for (int i = 0, j = a.length - 1; i < j; i++, j--) {
            int tmp = a[i]; a[i] = a[j]; a[j] = tmp;
        }
    }

    // ---------- Strings & Parsing ----------

    /**
     * Expand a super-tolerant “RLE”:
     * Pattern: letter + optional digits; digitless => count=1; non-digits ignored.
     * Caps repeats to 100 to avoid memory blowups. Null/empty -> "".
     */
    public static String expandRLESafe(String s) {
        if (s == null || s.isEmpty()) return "";
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < s.length();) {
            char ch = s.charAt(i++);
            if (!Character.isLetter(ch)) continue;     // skip non-letters
            // gather digits if any
            int n = 0, start = i;
            while (i < s.length() && Character.isDigit(s.charAt(i))) i++;
            if (i > start) {
                try {
                    n = Integer.parseInt(s.substring(start, i));
                } catch (NumberFormatException e) {
                    n = 1;
                }
            } else n = 1;
            n = Math.max(0, Math.min(n, 100));         // clamp
            for (int k = 0; k < n; k++) out.append(ch);
        }
        return out.toString();
    }

    /**
     * Parse CSV of ints permissively: null/empty -> empty; non-numeric tokens are skipped.
     */
    public static int[] parseCSVSafe(String csv) {
        if (csv == null || csv.trim().isEmpty()) return new int[0];
        String[] parts = csv.split(",");
        ArrayList<Integer> list = new ArrayList<>();
        for (String p : parts) {
            try {
                list.add(Integer.parseInt(p.trim()));
            } catch (Exception ignored) { /* skip */ }
        }
        int[] out = new int[list.size()];
        for (int i = 0; i < list.size(); i++) out[i] = list.get(i);
        return out;
    }

    // ---------- Light graph/tree with cycle guard ----------

    public static class Node {
        public int v;
        public List<Node> kids = new ArrayList<>();
        public Node(int v) { this.v = v; }
        public void add(Node n) { if (n != null) kids.add(n); }
    }

    /** Sum over a possibly cyclic graph; null -> 0; guards visited to avoid recursion errors. */
    public static int sumGraphSafe(Node root) {
        return sumGraphSafe(root, new HashSet<Node>());
    }

    private static int sumGraphSafe(Node n, Set<Node> vis) {
        if (n == null || vis.contains(n)) return 0;
        vis.add(n);
        long s = n.v;
        for (Node k : n.kids) s += sumGraphSafe(k, vis);
        if (s > Integer.MAX_VALUE) return Integer.MAX_VALUE;
        if (s < Integer.MIN_VALUE) return Integer.MIN_VALUE;
        return (int) s;
    }

    // ---------- Small stateful piece with null-safe keys ----------

    private static final Map<String,Integer> bag = new HashMap<>();

    /** Increments a counter for the given key (null becomes "null"). */
    public static int bumpSafe(String key) {
        String k = (key == null ? "null" : key);
        int next = bag.getOrDefault(k, 0) + 1;
        bag.put(k, next);
        return next;
    }

    /** Clears the internal map safely. */
    public static void clearState() { bag.clear(); }

    /** Size of internal map (for visibility). */
    public static int stickySize() { return bag.size(); }
}

