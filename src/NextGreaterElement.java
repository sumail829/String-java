import java.util.*;
//arr=[3,5,6,10,4]


class NextGreaterElement{
    static void nextGreater(int[] arr){
        int n=arr.length;
        int[] result=new int[n];

        for(int i=0;i<n;i++){
                result[i]=-1;
           for(int j=i+1;j<n;j++){
               if(arr[i]<arr[j]){
                   result[i]=arr[j];
                   break;
               }

           }
        }
        System.out.println(Arrays.toString(result));
    }
    public static void main(String[] args) {
        int[] arr = {3, 5, 6, 10, 4};

        nextGreater(arr);
    }

}

//using stack

class WithStack {

    static void nextGreater(int[] arr) {
        int n = arr.length;
        int[] result = new int[n];
        Stack<Integer> stack = new Stack<>();
        for (int i = n - 1; i >= 0; i--) {

            while (!stack.empty() && stack.peek() < arr[i]) {
                stack.pop();
            }

            if (stack.empty()) {
                result[i] = -1;
            } else {
                result[i] = stack.peek();
            }

            stack.push(arr[i]);


        }

        System.out.println(Arrays.toString(result));


    }

    public static void main(String[] args) {

        int[] arr = {3, 5, 6, 10, 4};

        nextGreater(arr);
    }


}

//
//Iteration 1: i = 4
//
//Current element = 4
//
//Stack is empty.
//- No greater element exists.
//        - result[4] = -1
//        - Push 4.
//Stack: [4]
//
//Iteration 2: i = 3
//
//Current element = 10
//        - Stack top is 4.
//        - Is 4 greater than 10? No.
//- Pop 4.
//        - Stack becomes empty.
//- result[3] = -1.
//        - Push 10.
//Stack: [10]
//
//Iteration 3: i = 2
//
//Current element = 6
//        - Stack top is 10.
//        - Is 10 greater than 6? Yes.
//- result[2] = 10.
//        - Push 6.
//Stack: [10, 6] (top = 6)
//
//Iteration 4: i = 1
//
//Current element = 5
//        - Stack top is 6.
//        - Is 6 greater than 5? Yes.
//- result[1] = 6.
//        - Push 5.
//Stack: [10, 6, 5] (top = 5)
//
//Iteration 5: i = 0
//
//Current element = 3
//        - Stack top is 5.
//        - Is 5 greater than 3? Yes.
//- result[0] = 5.
//        - Push 3.
//Stack: [10, 6, 5, 3] (top = 3)
//
//Result: [5, 6, 10, -1, -1]