package com.example;

// [B]08.01
public class Stack<T> {
    private final T value;
    private final Stack<T> next;

    private Stack(T value, Stack<T> next) {
        this.value = value;
        this.next = next;
    }

    public Stack() {
        this(null, null);
    }

    public boolean isEmpty() {
        return next == null;
    }

    public Stack<T> push(T v) {
        return new Stack<>(v, this);
    }

    public Stack<T> pop() {
        if (isEmpty()) throw new RuntimeException();
        return next;
    }

    public T peek() {
        if (isEmpty()) throw new RuntimeException();
        return value;
    }
}
