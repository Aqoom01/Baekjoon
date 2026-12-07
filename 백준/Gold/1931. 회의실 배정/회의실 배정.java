import java.io.*;
import java.util.*;

public class Main {
    static PriorityQueue<Meeting> pq = new PriorityQueue<>((a, b) -> {
        if(a.end == b.end) return a.start - b.start;
        return a.end - b.end;
    });
    
    public static void main(String[] args) throws IOException {
        int N = readInt();

        for(int i = 0; i < N; i++) {
            Meeting meet = new Meeting(readInt(), readInt());
            pq.offer(meet);
        }

        int answer = 0;
        int end = 0;
        while(!pq.isEmpty()) {
            Meeting cur = pq.poll();
            if(cur.start < end) continue;

            end = cur.end;
            answer++;
        }

        System.out.println(answer);
    }

    private static int readInt() throws IOException {
        int c;
        while((c = System.in.read()) <= 32) ;

        int n = c - '0';
        while((c = System.in.read()) > 47) {
            n *= 10;
            n += c - '0';
        }

        return n;
    }
}

class Meeting {
    int start, end;

    Meeting(int s, int e) {
        this.start = s;
        this.end = e;
    }
}