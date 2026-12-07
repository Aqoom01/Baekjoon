import java.io.*;
import java.util.*;

public class Main {
    private static PriorityQueue<Class> pq = new PriorityQueue<>((a, b) -> {
        if(a.start == b.start) return a.end - b.end;
        return a.start - b.start;
    });
    private static PriorityQueue<Integer> rooms = new PriorityQueue<>();

    public static void main(String[] args) throws Exception {
        int N = readInt();
        for(int i = 0; i < N; i++) pq.offer(new Class(readInt(), readInt()));

        while(!pq.isEmpty()) {
            Class cur = pq.poll();
            classProgress(cur);
        }

        System.out.println(rooms.size());
    }

    private static void classProgress(Class cur) {
        if(!rooms.isEmpty() && rooms.peek() <= cur.start)
            rooms.poll();

        rooms.offer(cur.end);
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

class Class {
    int start, end;

    Class(int s, int e) {
        this.start = s;
        this.end = e;
    }
}