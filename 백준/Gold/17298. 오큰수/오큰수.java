import java.io.*;
import java.util.*;

public class Main {
    private static int N;
    private static int[] nge;
    private static int[] seq;
    private static List<Integer> forCheck;
    
    public static void main(String[] args) throws IOException {
        init();
        solve();
        output();
    }

    private static void init() throws IOException {
        N = readInt();
        nge = new int[N];
        seq = new int[N];
        forCheck = new ArrayList<>();
        
        Arrays.fill(nge, -1);
        for(int i = 0; i < N; i++) seq[i] = readInt();
        forCheck.add(0);
    }

    private static void solve() {
        for(int i = 1; i < N; i++) {
            for(int j = forCheck.size() - 1; j >= 0; j--) {
                int index = forCheck.get(j);
                
                if(seq[index] < seq[i]) {
                    nge[index] = seq[i];
                    forCheck.remove(j);
                }
                else break;
            }
            forCheck.add(i);
        }
    }

    private static void output() {
        StringBuilder sb = new StringBuilder();
        for(int ele : nge) sb.append(ele).append(" ");
        System.out.print(sb);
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