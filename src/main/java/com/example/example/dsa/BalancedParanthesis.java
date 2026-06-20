package com.example.example.dsa;

import java.util.Stack;

public class BalancedParanthesis {

    public static void main(String args[])
    {
        String input="{[()]}";
        Stack<Character> s=new Stack<>();
        String output=null;
        for(char c:input.toCharArray())
        {
            if(c=='(' || c=='[' || c=='{' )
            s.push(c);
            else if(c==']' || c=='}' || c==')')
            {
                if(s.isEmpty())
                    output="NO";
                char top=s.pop();
                if ((c == ')' && top != '(') ||
                        (c == '}' && top != '{') ||
                        (c == ']' && top != '[')) {
                    output= "NO";
                }
            }
        }
    }
}
