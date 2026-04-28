package com.sk.jarvis.stack;

public class LinkedListStack<T> implements IStack<T>{

    private int size =0;
    private Node<T> top;

    public LinkedListStack() {
    }

    public LinkedListStack(T data){
        this.top = newNode(data);
        this.size++;
    }

    @Override
    public void push(T data) {
        Node<T> newNode = newNode(data);
        if(this.size ==0){
            this.top = newNode;
        }else{
            newNode.setNext(this.top);
            this.top = newNode;
        }
        this.size++;
    }

    @Override
    public T pop() {
        Node<T> temp = this.top;
        this.top = temp.getNext();
        this.size--;
        return temp.getData();
    }

    @Override
    public void peek() {
        System.out.println(this.top.getData());
    }

    @Override
    public int size() {
        return this.size;
    }


    private Node<T> newNode(T data){
        return new Node<T>(data);
    }

    private static class Node<T>{
        private T data;
        private Node<T> next;

        public Node() {
        }

        public Node(T data) {
            this.data = data;
        }

        public T getData() {
            return data;
        }

        public void setData(T data) {
            this.data = data;
        }

        public Node<T> getNext() {
            return next;
        }

        public void setNext(Node<T> next) {
            this.next = next;
        }
    }
}
