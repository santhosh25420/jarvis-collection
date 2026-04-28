package com.sk.jarvis.stack;

public interface IStack<T> {
    public void push(T data);
    public T pop();
    public void peek();

    public int size();
}
