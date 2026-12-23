
import java.util.*;

class TrapRainWater {

    static int trapWater(int[] arr) {

        int n = arr.length;
        Stack<Integer> stack = new Stack<>();
        int totalWater = 0;

        for (int i = 0; i < n; i++) {

            while (!stack.isEmpty() &&
                    arr[stack.peek()] < arr[i]) {      //0,1,0,2,1,0,1,3,2,1,2,1

                int bottom = stack.pop();

                if (stack.isEmpty()) {
                    break;
                }

                int left = stack.peek();

                int width = i - left - 1;

                int waterHeight =
                        Math.min(arr[left], arr[i]) - arr[bottom];

                int water = width * waterHeight;

                totalWater += water;
            }

            stack.push(i);
        }

        return totalWater;
    }

    public static void main(String[] args) {
        int[] arr = {0,1,0,2,1,0,1,3,2,1,2,1};

        System.out.println(trapWater(arr));
    }
}
