
import java.util.ArrayList;

public class MinadnMaxinArray {

    public ArrayList<Integer> getMinMax(int[] arr) {
        ArrayList<Integer> result = new ArrayList<>();

        int n = arr.length;
        int min, max, i;

        if(n == 0){
            return result;
        }


        if (n % 2 == 1) {
            min = max = arr[0];
            i = 1;
        } else {
            if (arr[0] < arr[1]) {
                min = arr[0];
                max = arr[1];
            } else {
                max = arr[0];
                min = arr[1];
            }
            i = 2;
        }

        while (i < n - 1) {
            if (arr[i] < arr[i + 1]) {
                min = Math.min(min, arr[i]);
                max = Math.max(max, arr[i + 1]);
            } else {
                min = Math.min(min, arr[i + 1]);
                max = Math.max(max, arr[i]);
            }
            i += 2;
        }

        result.add(min);
        result.add(max);

        return result;
    }

    public static void main(String[] args) {
        MinadnMaxinArray obj = new MinadnMaxinArray();

        int[] arr = {3, 5, 1, 8, 2, 9};

        System.out.println(obj.getMinMax(arr));
    }
}
