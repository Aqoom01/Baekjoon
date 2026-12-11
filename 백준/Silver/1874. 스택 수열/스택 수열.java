import java.io.*;
import java.util.*;

public class Main {
    private static Deque<Integer> stack;
    private static Queue<Integer> target;
    private static List<String> answer;
    
    public static void main(String[] args) throws Exception {
        init();
        if(solve()) sout();
        else System.out.println("NO");
    }

    private static void init() throws Exception {
        stack = new ArrayDeque<>();
        target = new ArrayDeque<>();
        answer = new ArrayList<>();
        
        int N = readInt();
        for(int i = 0; i < N; i++) {
            int cur = readInt();
            target.offer(cur);
        }
    }

    private static boolean solve() {
        int current = 1;

        while(!target.isEmpty()) {
            int curTarget = target.poll();

            while(current <= curTarget) {
                stack.addLast(current++);
                answer.add("+");
            }

            if(stack.isEmpty() || stack.peekLast() != curTarget)
                return false;

            stack.removeLast();
            answer.add("-");
        }

        return true;
    }

    private static void sout() {
        for(String str : answer) System.out.println(str);
    }

    private static int readInt() throws IOException {
        int c;
        while((c = System.in.read()) <= 32);

        int n = c - '0';
        while((c = System.in.read()) > 47) {
            n *= 10;
            n += c - '0';
        }

        return n;
    }
}