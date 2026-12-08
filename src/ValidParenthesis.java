import java.util.*;

class ValidParenthesis{
    static boolean validParenthesis(String str){
       Stack <Character> stack=new Stack<>();
       for(int i=0;i<str.length();i++){
           char c=str.charAt(i);
           if(c=='('||c=='{'||c=='['){
               stack.push(c);
           }
           else{
               if(stack.isEmpty()){
                   return false;
               }
               char top=stack.pop();

               if(c==')'&& top!='('){
                   return false;
               }

               if (c == '}' && top != '{') {
                   return false;
               }

               if (c == ']' && top != '[') {
                   return false;
               }

           }
       }
        return stack.isEmpty();
    }
    public static void main(String[] args) {

        System.out.println(validParenthesis("{[()]}")); // true
        System.out.println(validParenthesis("([)]"));   // false
        System.out.println(validParenthesis("({})"));   // true
        System.out.println(validParenthesis("((("));    // false
    }
}