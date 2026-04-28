package com.sk.jarvis.stack;

public class Client {

    public static void main(String [] args){
        IStack<Integer> stack = new LinkedListStack<>();

        stack.push(1);
        stack.push(2);
        stack.push(3);

        stack.peek();
        System.out.println(stack.pop());
        stack.peek();

    }
}
