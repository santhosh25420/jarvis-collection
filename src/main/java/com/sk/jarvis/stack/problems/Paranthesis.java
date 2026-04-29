package com.sk.jarvis.stack.problems;

import com.sk.jarvis.stack.IStack;
import com.sk.jarvis.stack.LinkedListStack;

import java.util.Arrays;
import java.util.List;

public class Paranthesis {

    public static void main(String [] args){
        String valid1= "({[]})";
        String invalid1 = "()}{";
        String valid2 = "({)}";
        System.out.println(isValid(valid1));
        System.out.println(isValid(invalid1));
        System.out.println(isValid(valid2));
    }

    private static  boolean isValid(String expression){

        IStack<Character> expressionStack = new LinkedListStack<>();
        char[] charArray = expression.toCharArray();
        List<Character> openParanthesis = Arrays.asList('(','{','[');
        for(char c: charArray){
            if(openParanthesis.contains(c)){
                expressionStack.push(c);
            }else{
                if(expressionStack.size()==0) return false;
                expressionStack.pop();
            }
        }
        return expressionStack.size()==0;
    }
}
