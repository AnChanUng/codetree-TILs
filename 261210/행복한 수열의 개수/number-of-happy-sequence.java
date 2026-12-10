import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();
        int[][] grid = new int[n][n];

        for(int i=0; i<n; i++)
            for(int j=0; j<n; j++)
                grid[i][j] = sc.nextInt();

        int happyCnt = 0;
        for(int i=0; i<n; i++) {
            int curNum = -1;
            int cnt = 0;
            for(int j=0; j<n; j++) {
                if(curNum == -1) {
                    curNum = grid[i][j];
                }

                if(grid[i][j] == curNum) {
                    cnt++;
                } else {
                    cnt = 1;
                    curNum = grid[i][j];
                }

                if(cnt >= m) {
                    happyCnt++;
                    break;
                }
            }
        }

        for(int i=0; i<n; i++) {
            int curNum = -1;
            int cnt = 0;
            for(int j=0; j<n; j++) {

                if(curNum == -1) {
                    curNum = grid[j][i];
                }

                if(grid[j][i] == curNum) {
                    cnt++;
                } else {
                    cnt = 1;
                    curNum = grid[j][i];
                }

                if(cnt >= m) {
                    happyCnt++;
                    break;
                }
            }
        }

        System.out.println(happyCnt);
    }
}