package com.sk.list;

import java.util.Optional;

public interface IList<T> extends Iterable<T> {

    public boolean prepend(T data);
    public boolean append(T data);
    public void delete();
    public void remove();
    public boolean insert(int pos, T data);
    public void remove(int pos);
    public Optional<T> find(T data);
    public void reverse();
    public int size();

}
