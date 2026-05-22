import java.util.Scanner;
import java.util.TreeMap;
public class SP_DSE_Problem1 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int N = sc.nextInt();
		int[][] intervals = new int[N][3];
		for(int i=0;i<N;i++) {
			for(int j=0;j<3;j++) {
				intervals[i][j] = sc.nextInt();
			}
		}
		
		TreeMap<Integer, Integer> map = new TreeMap<>();
		for(int i=0;i<N;i++) {
			int start = intervals[i][0];
			int end = intervals[i][1];
			int score = intervals[i][2];
			
			map.put(start, map.getOrDefault(start, 0) + score);
			map.put(end+1, map.getOrDefault(end+1, 0) - score);
		}
		
		System.out.println(map);
		int current = 0;
		int max = 0;
		for(int value : map.values()) {
			current += value;
			max = Math.max(current, max);
			System.out.println(current + ", " + max);
		}
	}
}
