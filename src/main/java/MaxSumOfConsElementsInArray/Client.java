package MaxSumOfConsElementsInArray;

public class Client {
    static void main() {
        int[] arr = {9479,488,2374, 1583, 5863, 7811, 6916, 1685, 3960};
        int k = 5;
        int l = 0;
        int r = k - 1;
        int sum = 0;
        int msum = 0;
        for (int i = 0; i < k; i++) {
            sum += arr[i];
        }
        msum = sum;
        System.out.println("initital sum"+sum);

        while (l < r && r<arr.length-1) {
                sum = sum - arr[l] + arr[r+1];
                l++;
                r++;
                msum = Math.max(msum,sum);
        }
        System.out.println(msum);
    }
}
