import java.util.*;
import java.io.*;
/*
    1~n이하 수중 m개 고르기

    알고리즘: dfs, 조합
*/
public class Main {
    static int[] arr;
    static int[] pick;
    static int n, m;
    static int cnt;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        m = sc.nextInt();
        // Please write your code here.
        
        arr = new int[n];
        pick = new int[m];
        for(int i=1; i<=n; i++) {
            arr[i-1] = i;
        }

        cnt = 0;
        dfs(0, 0);
    }

    private static void dfs(int start, int depth) {
        if(depth == m) {
            //System.out.println(Arrays.toString(pick));
            for(int i=0; i<pick.length; i++) {
                System.out.print(pick[i] + " ");
            }
            System.out.println();
            return;
        }

        for(int i=start; i<n; i++) {
            pick[depth] = arr[i];
            dfs(i+1, depth+1);
        }
    }
}