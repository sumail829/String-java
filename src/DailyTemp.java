import java.util.*;

class DailyTemp{
    static void dailyTemp(int[] arr){
        int n=arr.length;
        Stack <Integer> stack=new Stack<>();
        int[] result=new int[n];
        for(int i=0;i<n;i++){

            while(!stack.empty() && arr[stack.peek()]<arr[i]){
                int previousIndex = stack.pop();

                result[previousIndex] = i - previousIndex;
            }


            stack.push(i);
        }
        System.out.print(Arrays.toString(result));
    }

    public static void main(String[] args){
        int[] arr={73,74,75,71,69,72,76,73};
        dailyTemp(arr);
    }
}