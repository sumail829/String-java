import java.util.*;
//arr=[100,80,60,70,60,75,85]
class StockSpan{
    static void stockSpan(int[] arr){
        int n=arr.length;
        Stack <Integer> stack=new Stack<>();
        int[] result=new int[n];
        for(int i=0;i<arr.length;i++){

            while(!stack.isEmpty() && arr[stack.peek()] <=arr[i]){   //100<=80 ,

                stack.pop();

            }
            if (stack.isEmpty()) {
                result[i] = i + 1;
            } else {
                result[i] = i - stack.peek();
            }
            stack.push(i);
        }
        System.out.print(Arrays.toString(result));

    }
    public  static void main (String[] args){
        int arr[]={100,80,60,70,60,75,85};
        stockSpan(arr);
    }

}