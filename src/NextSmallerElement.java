import java.util.*;
//3,5,2,10,4



class NextSmallerElement{
    static void nextSmaller(int[] arr){
        int n=arr.length;
        Stack <Integer> stack=new Stack<>();
        int[] result=new int[n];

        for(int i=n-1;i>=0;i--){
            while(!stack.empty()&& stack.peek()>=arr[i]){
                stack.pop();
            }
            if(stack.empty()){
                result[i]=-1;
            }else{
                result[i]=stack.peek();
            }
            stack.push(arr[i]);
        }
        System.out.print(Arrays.toString(result));

    }
    public static void main(String[] args) {
        int[] arr = {3,5,2,10,4};

        nextSmaller(arr);
    }
}