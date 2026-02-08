import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

class Result {
    public static List<Integer> getHighLoadTimestamps(List<Integer> load) {
        int n = load.size();
        long sum = 0L;
        for (int value : load) {
            sum += value;
        }

        long threshold = 2L * sum;
        List<Integer> result = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            long scaled = (long) load.get(i) * n;
            if (scaled > threshold) {
                result.add(i);
            }
        }
        return result;
    }
}

public class Solution {
    public static void main(String[] args) throws Exception {
        FastScanner scanner = new FastScanner(System.in);
        Integer nValue = scanner.nextInt();
        if (nValue == null) {
            return;
        }

        int n = nValue;
        List<Integer> load = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            Integer value = scanner.nextInt();
            if (value == null) {
                break;
            }
            load.add(value);
        }

        List<Integer> result = Result.getHighLoadTimestamps(load);
        StringBuilder output = new StringBuilder();
        for (int i = 0; i < result.size(); i++) {
            if (i > 0) {
                output.append(' ');
            }
            output.append(result.get(i));
        }
        System.out.print(output.toString());
    }

    private static final class FastScanner {
        private final InputStream input;
        private final byte[] buffer = new byte[1 << 16];
        private int pointer;
        private int length;

        private FastScanner(InputStream input) {
            this.input = input;
        }

        private Integer nextInt() throws Exception {
            int value = 0;
            int sign = 1;
            int c = read();
            while (c != -1 && c <= ' ') {
                c = read();
            }
            if (c == -1) {
                return null;
            }
            if (c == '-') {
                sign = -1;
                c = read();
            }
            while (c > ' ') {
                value = value * 10 + (c - '0');
                c = read();
            }
            return value * sign;
        }

        private int read() throws Exception {
            if (pointer >= length) {
                length = input.read(buffer);
                pointer = 0;
                if (length <= 0) {
                    return -1;
                }
            }
            return buffer[pointer++];
        }
    }
}
