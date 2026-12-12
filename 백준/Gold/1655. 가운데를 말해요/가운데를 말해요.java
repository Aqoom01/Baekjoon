import java.io.*;
import java.util.*;

public class Main {
    private static int N;
    private static PriorityQueue<Integer> left, right;
    private static List<Integer> answers;
    
    public static void main(String[] args) throws IOException {
        init();
        solve();
        output();
    }

    private static void init() throws IOException {
        N = readInt();
        left = new PriorityQueue<>((a, b) -> b - a);
        right = new PriorityQueue<>((a, b) -> a - b);
        answers = new ArrayList<>();
    }

    private static void solve() throws IOException {
        for(int i = 0; i < N; i++) {
            int input = readInt();
            if(left.size() == right.size()) left.offer(input);
            else right.offer(input);

            if(!right.isEmpty() && left.peek() > right.peek()) {
                int l = left.poll();
                int r = right.poll();

                left.offer(r);
                right.offer(l);
            }

            answers.add(left.peek());
        }
    }

    private static void output() {
        for(int ele : answers) System.out.println(ele);
    }

    private static int readInt() throws IOException {
        int c;
        while((c = System.in.read()) <= 32);

        boolean negative = c == '-';
        if(negative) c = System.in.read();

        int n = c - '0';
        while((c = System.in.read()) > 47) {
            n = n * 10 + c - '0';
        }

        return negative ? -n : n;
    }
}