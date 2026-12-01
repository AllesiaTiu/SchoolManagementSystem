package com.mycompany.schoolmanagementproject.datastructures;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.function.Predicate;

public class CustomArrayList<T> implements Iterable<T> {

    private Object[] data;
    private int size;

    public CustomArrayList() {
        this(10);
    }

    public CustomArrayList(int initialCapacity) {
        if (initialCapacity < 1) {
            initialCapacity = 10;
        }
        this.data = new Object[initialCapacity];
        this.size = 0;
    }

    public CustomArrayList(ArrayList<T> source) {
        this(source != null && source.size() > 10 ? source.size() : 10);
        if (source != null) {
            addAll(source);
        }
    }

    public void add(T item) {
        ensureCapacity();
        data[size++] = item;
    }

    public void addAll(ArrayList<T> items) {
        if (items == null) return;
        for (T item : items) {
            add(item);
        }
    }

    @SuppressWarnings("unchecked")
    public T get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        return (T) data[index];
    }

    public void set(int index, T item) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        data[index] = item;
    }

    @SuppressWarnings("unchecked")
    public T remove(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        T removed = (T) data[index];
        for (int i = index; i < size - 1; i++) {
            data[i] = data[i + 1];
        }
        data[--size] = null;
        return removed;
    }

    public void removeIf(Predicate<T> filter) {
        for (int i = size - 1; i >= 0; i--) {
            if (filter.test(get(i))) {
                remove(i);
            }
        }
    }

    public void clear() {
        for (int i = 0; i < size; i++) {
            data[i] = null;
        }
        size = 0;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean contains(T item) {
        return indexOf(item) != -1;
    }

    public int indexOf(T item) {
        for (int i = 0; i < size; i++) {
            if (item == null && data[i] == null) return i;
            if (item != null && item.equals(data[i])) return i;
        }
        return -1;
    }

    public ArrayList<T> toArrayList() {
        ArrayList<T> result = new ArrayList<>(size);
        for (int i = 0; i < size; i++) {
            result.add(get(i));
        }
        return result;
    }

    private void ensureCapacity() {
        if (size == data.length) {
            data = Arrays.copyOf(data, data.length * 2);
        }
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            private int cursor = 0;

            @Override
            public boolean hasNext() {
                return cursor < size;
            }

            @Override
            public T next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                return get(cursor++);
            }
        };
    }
}