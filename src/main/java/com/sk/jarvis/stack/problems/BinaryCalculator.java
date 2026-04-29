package com.sk.jarvis.stack.problems;

import com.sk.jarvis.stack.IStack;
import com.sk.jarvis.stack.LinkedListStack;


public class BinaryCalculator {

    public static void main(String [] args){
        getBinary(50);
        System.out.println();
        getBinary(25);
    }

    private static void getBinary(int num){
        IStack<Integer> binaryStack = new LinkedListStack<>();
        while(num>0){
            binaryStack.push(num%2);
            num = num /2;
        }
        while(binaryStack.size() != 0){
            System.out.println(binaryStack.pop());
        }
    }
}
