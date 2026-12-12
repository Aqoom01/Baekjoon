import java.io.*;
import java.util.*;

public class Main {
    private static BufferedReader br;
    private static int T, N;
    private static List<String> function;
    private static Deque<Integer> arr;
    private static List<String> answers;
    
    public static void main(String[] args) throws IOException {
        init();
        solve();
        output();
    }

    private static void init() throws IOException {
        br = new BufferedReader(new InputStreamReader(System.in));
        T = Integer.parseInt(br.readLine());
        answers = new ArrayList<>();
    }
    
    private static void initCase() throws IOException {
        function = new ArrayList<>();
        arr = new ArrayDeque<>();
    
        String input = br.readLine();
        for(int i = 0; i < input.length(); i++) 
            function.add(String.valueOf(input.charAt(i)));
    
        N = Integer.parseInt(br.readLine());
    
        String str = br.readLine();
        StringTokenizer st = new StringTokenizer(str, "[],");
        while(st.hasMoreTokens()) 
            arr.addLast(Integer.parseInt(st.nextToken()));
    }

    private static void solve() throws IOException {
        for(int t = 0; t < T; t++) {
            initCase();

            boolean reversed = false;
            boolean error = false;

            for(String f : function) {
                if(f.equals("R")) reversed = !reversed;
                else {
                    if(arr.isEmpty()) {
                        error = true;
                        break;
                    }

                    if(reversed) arr.removeLast();
                    else arr.removeFirst();
                }
            }

            if(error) answers.add("error");
            else answers.add(makeAnswer(reversed));
        }
    }

    private static String makeAnswer(boolean reversed) {
        StringBuilder sb = new StringBuilder();
        sb.append("[");

        while(!arr.isEmpty()) {
            if(reversed) sb.append(arr.removeLast());
            else sb.append(arr.removeFirst());

            if(!arr.isEmpty()) sb.append(",");
        }

        sb.append("]");
        return sb.toString();
    }

    private static void output() {
        StringBuilder sb = new StringBuilder();
        for(String answer : answers) sb.append(answer).append("\n");
        System.out.print(sb);
    }
}