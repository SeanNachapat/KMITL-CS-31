import java.util.Arrays;
import java.util.PriorityQueue;

public class Solution_680123 {

    public static void main(String[] args) {
        Solution_680123 sol = new Solution_680123();
        int[][] points = { { 3, 3 }, { 5, -1 }, { -2, 4 } };

        System.out.println(Arrays.deepToString(sol.kClosest(points, 1)));
        System.out.println(Arrays.deepToString(sol.kClosest(points, 2)));
    }

    public int[][] kClosest(int[][] points, int k) {
        return pq(points, k);
        // return partition_caller(points, k);
    }

    private int[][] pq(int[][] points, int K) {
        // expected runtime is O(n log K)
        int[][] ans = new int[K][2];
        PriorityQueue<int[]> heap = new PriorityQueue<int[]>(
                (p1, p2) -> (p2[0] * p2[0] + p2[1] * p2[1]) - (p1[0] * p1[0] + p1[1] * p1[1]));

        /* your code */
        for (int[] p : points) {
            heap.offer(p);
            if (heap.size() == K + 1) {
                heap.poll();
            }
        }

        for (int i = K - 1; i >= 0; i--) {
            ans[i] = heap.poll();
        }

        return ans;
    }

    private int[][] partition_caller(int[][] points, int K) {
        // expected average runtime is O(n)
        int left = 0, right = points.length - 1;
        while (left <= right) {
            int pivot = partition(points, left, right);
            if (pivot < K)
                left = pivot + 1;
            else if (K < pivot)
                right = pivot - 1;
            else
                break;
        }
        return Arrays.copyOfRange(points, 0, K);
    }

    private int partition(int[][] points, int left, int right) {
        
        /* your code */
        int[] pivot = points[left];
        while (left < right) {
            while (left < right && compare(points[right], pivot) >= 0) {
                right--;
            }
            points[left] = points[right];

            while (left < right && compare(points[left], pivot) <= 0) {
                left++;
            }
            points[right] = points[left];
        }
        points[left] = pivot;

        return left;
    }

    private int compare(int[] p1, int[] p2) {
        return (p1[0] * p1[0] + p1[1] * p1[1]) - (p2[0] * p2[0] + p2[1] * p2[1]);
    }
}