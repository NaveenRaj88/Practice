package Easy;

import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Set;
import java.util.Stack;

public class ValidParentheses {

  void main(String[] args) {
        String s = "()";
      System.out.println(isValid(s));
    }

    private static boolean isValid(String s){
        ArrayDeque<Character> deque = new ArrayDeque<>();
        int i=0;
        while(i < s.length()){
            char current = s.charAt(i);

            switch (current){
                case '(':
                case '[':
                case '{':
                    deque.push(current);
                    break;
                case ')':
                case ']':
                case '}':
                    if(deque.isEmpty()){
                        return false;
                    }
                    char opening = deque.pop();
                    if((opening == '(' && current != ')') ||
                            (opening == '[' && current != ']') ||
                            (opening == '{' && current != '}')){
                        return false;
                    }
                    break;
            }
            i++;
        }
        return deque.isEmpty();

    }
}
