import java.io.*;
import java.util.*;

public class Main {
    static int[] from;
    static int[] to;
    static int[] parent;
    static int[] size;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        from = new int[m];
        to = new int[m];

        for(int i=0; i<m; i++) {
            st = new StringTokenizer(br.readLine());
            from[i] = Integer.parseInt(st.nextToken());
            to[i] = Integer.parseInt(st.nextToken());
        }

        parent = new int[2*n+1];
        size = new int[2*n+1];

        for(int i=1; i<=2*n; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        int answer = 1;

        for(int i=0; i<m; i++) {
            int a = from[i];
            int b = to[i];

            // a와 b가 이미 같은 팀이면 모순
            if(find(a) == find(b)) {
                answer = 0;
                break;
            }

            // a와 b는 서로 다른 팀
            union(a, b+n);
            union(a+n, b);
        }

        System.out.println(answer);
    }

    private static int find(int x) {
        if(parent[x] == x) {
            return x;
        }

        return parent[x] = find(parent[x]);
    }

    private static boolean union(int a, int b) {
        a = find(a);
        b = find(b);

        if(a == b) return false;

        if(size[a] < size[b]) {
            int temp = a;
            a = b;
            b = temp;
        }

        parent[b] = a;
        size[a] += size[b];

        return true;
    }
}