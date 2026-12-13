import java.io.*;
import java.util.StringTokenizer;

public class Main {
    static void swap(long[] a, int i, int j) {
        long temp = a[i];
        a[i] = a[j];
        a[j] = temp;
    }

    static boolean less(long[] a, long[] b, int start) {
        for (int i = start; i < a.length; i++) {
            if (a[i] != b[i]) return a[i] < b[i];
        }
        return false;
    }

    static boolean sorted(long[] a, int start) {
        for (int i = start + 1; i < a.length; i++) {
            if (a[i] < a[i - 1]) return false;
        }
        return true;
    }

    // При равных минимумах рассматриваем разные варианты обмена.
    // Это важно, когда число оставшихся обменов ограничено.
    static long[] minimize(long[] a, int start, int k) {
        for (int i = start; i < a.length - 1 && k > 0; i++) {
            long min = a[i];
            int last = i, count = 1;
            for (int j = i + 1; j < a.length; j++) {
                if (a[j] < min) {
                    min = a[j];
                    last = j;
                    count = 1;
                } else if (a[j] == min) {
                    last = j;
                    count++;
                }
            }

            // Если минимум уже на месте, обмен не нужен.
            if (a[i] == min) continue;

            // При единственном минимуме выбор однозначен.
            // При одном оставшемся обмене выгоден самый правый минимум.
            // Если обменов хватит на всю сортировку, выбор не важен.
            if (count == 1 || k == 1 || k >= a.length - i - 1) {
                swap(a, i, last);
                k--;
                continue;
            }

            long[] best = null;
            for (int j = last; j > i; j--) {
                if (a[j] != min) continue;
                long[] candidate = a.clone();
                swap(candidate, i, j);
                candidate = minimize(candidate, i + 1, k - 1);
                if (best == null || less(candidate, best, i)) {
                    best = candidate;
                    // Отсортированный суффикс уже оптимален.
                    if (sorted(best, i)) break;
                }
            }
            return best;
        }
        return a;
    }

    public static void main(String[] args) throws IOException {
        FastScanner in = new FastScanner();
        PrintWriter out = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));
        int n = in.nextInt();
        int k = in.nextInt();
        long[] a = new long[n];
        for (int i = 0; i < n; i++) a[i] = in.nextLong();
        long[] result = minimize(a, 0, k);
        printArray(result, out);
        out.flush();
    }

    static void printArray(long[] a, PrintWriter out) {
        for (int i = 0; i < a.length; i++) {
            if (i > 0) out.print(" ");
            out.print(a[i]);
        }
        out.println();
    }

    static class FastScanner {
        private final BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        private StringTokenizer tokens = new StringTokenizer("");

        String next() throws IOException {
            while (!tokens.hasMoreTokens()) {
                String line = reader.readLine();
                if (line == null) throw new EOFException();
                tokens = new StringTokenizer(line);
            }
            return tokens.nextToken();
        }

        int nextInt() throws IOException { return Integer.parseInt(next()); }
        long nextLong() throws IOException { return Long.parseLong(next()); }
    }
}
