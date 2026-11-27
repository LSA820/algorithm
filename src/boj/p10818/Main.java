package boj.p10818;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine()); // 정수 개수
        String line = br.readLine();
        String[] sarr = line.split(" ");

        int[] arr = new int[N];
        for (int i = 0; i < sarr.length; i++) {
            arr[i] = Integer.parseInt(sarr[i]);
        }
        int max = arr[0];
        int min = arr[0];
        for (int i = 0; i < arr.length; i++) {
            max = Math.max(arr[i], max);
            min = Math.min(arr[i], min);
        }
        System.out.println(min + " " + max);
    }
}