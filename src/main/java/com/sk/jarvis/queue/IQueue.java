package com.sk.jarvis.queue;

public interface IQueue<T> {

    public void enqueue(T data);
    public T dequeue();
    public int size();

}
