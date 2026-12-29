package DynamicImplementation;

import java.util.Objects;


public class CustomArrayListUsingGenerics<T> {

    private T[] arr;
    private int size;
    private int capacity;

    private static final int DEFAULT_CAPACITY = 10;


    @SuppressWarnings("unchecked")
    public CustomArrayListUsingGenerics() {
        this.capacity = DEFAULT_CAPACITY;
        this.arr = (T[]) new Object[capacity];
        this.size = 0;
    }


    public void add(T value) {

        if (size == capacity) {
            resize();
        }

        arr[size++] = value;
    }


    public void insert(T ele) {
        add(ele);
    }


    @SuppressWarnings("unchecked")
    private void resize() {

        capacity *= 2;

        T[] newArr = (T[]) new Object[capacity];

        for (int i = 0; i < size; i++) {
            newArr[i] = arr[i];
        }

        arr = newArr;
    }


    @SuppressWarnings("unchecked")
    private void shrink() {

        capacity /= 2;

        T[] newArr = (T[]) new Object[capacity];

        for (int i = 0; i < size; i++) {
            newArr[i] = arr[i];
        }

        arr = newArr;
    }


    public void insertFirst(T ele) {

        if (size == capacity) {
            resize();
        }

        for (int i = size - 1; i >= 0; i--) {
            arr[i + 1] = arr[i];
        }

        arr[0] = ele;
        size++;
    }


    public void insertAt(T ele, int index) {

        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Invalid index: " + index);
        }

        if (index == size) {
            add(ele);
            return;
        }

        if (size == capacity) {
            resize();
        }

        for (int i = size - 1; i >= index; i--) {
            arr[i + 1] = arr[i];
        }

        arr[index] = ele;
        size++;
    }


    public void insertAll(CustomArrayListUsingGenerics<? extends T> ob) {

        int n = ob.size();

        if (size + n > capacity) {

            while (size + n > capacity) {
                resize();
            }
        }

        for (int i = 0; i < n; i++) {
            arr[size++] = ob.get(i);
        }
    }


    public void insertAllAt(CustomArrayListUsingGenerics<? extends T> ob, int index) {

        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Invalid index: " + index);
        }

        int n = ob.size();

        if (n == 0) {
            return;
        }


        Object[] temp = new Object[n];

        for (int i = 0; i < n; i++) {
            temp[i] = ob.get(i);
        }


        while (size + n > capacity) {
            resize();
        }


        for (int i = size - 1; i >= index; i--) {
            arr[i + n] = arr[i];
        }


        for (int i = 0; i < n; i++) {
            @SuppressWarnings("unchecked")
            T ele = (T) temp[i];

            arr[index + i] = ele;
        }

        size += n;
    }


    public T get(int index) {

        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Invalid index: " + index);
        }

        return arr[index];
    }


    public void deleteLast() {

        if (isEmpty()) {
            System.out.println("ArrayList is Empty");
            return;
        }

        arr[size - 1] = null;
        size--;

        if (size < capacity / 4 && capacity > DEFAULT_CAPACITY) {
            shrink();
        }
    }


    public void deleteFirst() {

        if (isEmpty()) {
            System.out.println("ArrayList is Empty");
            return;
        }

        for (int i = 0; i < size - 1; i++) {
            arr[i] = arr[i + 1];
        }

        arr[size - 1] = null;
        size--;

        if (size < capacity / 4 && capacity > DEFAULT_CAPACITY) {
            shrink();
        }
    }


    public void deleteEle(T ele) {

        if (isEmpty()) {
            System.out.println("ArrayList is Empty");
            return;
        }

        int k = 0;

        for (int i = 0; i < size; i++) {

            if (!Objects.equals(arr[i], ele)) {
                arr[k++] = arr[i];
            }
        }


        for (int i = k; i < size; i++) {
            arr[i] = null;
        }

        size = k;

        if (size < capacity / 4 && capacity > DEFAULT_CAPACITY) {
            shrink();
        }
    }


    public void deleteAt(int index) {
        remove(index);
    }


    public void remove(int index) {

        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Invalid index: " + index);
        }

        for (int i = index; i < size - 1; i++) {
            arr[i] = arr[i + 1];
        }

        arr[size - 1] = null;
        size--;

        if (size < capacity / 4 && capacity > DEFAULT_CAPACITY) {
            shrink();
        }
    }


    public void deleteAll(CustomArrayListUsingGenerics<? extends T> ob) {


        Object[] temp = new Object[ob.size()];

        for (int i = 0; i < ob.size(); i++) {
            temp[i] = ob.get(i);
        }

        for (int i = 0; i < temp.length; i++) {

            @SuppressWarnings("unchecked")
            T ele = (T) temp[i];

            deleteEle(ele);
        }
    }


    public void updateFirst(T ele) {

        if (isEmpty()) {
            throw new IndexOutOfBoundsException("ArrayList is Empty");
        }

        arr[0] = ele;
    }


    public void updateLast(T ele) {

        if (isEmpty()) {
            throw new IndexOutOfBoundsException("ArrayList is Empty");
        }

        arr[size - 1] = ele;
    }


    public void update(T old, T ele) {

        for (int i = 0; i < size; i++) {

            if (Objects.equals(arr[i], old)) {
                arr[i] = ele;
            }
        }
    }


    public void updateAt(T ele, int index) {

        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Invalid index: " + index);
        }

        arr[index] = ele;
    }


    public boolean search(T ele) {

        for (int i = 0; i < size; i++) {

            if (Objects.equals(arr[i], ele)) {
                return true;
            }
        }

        return false;
    }


    public int firstIndex(T ele) {

        for (int i = 0; i < size; i++) {

            if (Objects.equals(arr[i], ele)) {
                return i;
            }
        }

        return -1;
    }


    public int lastIndex(T ele) {

        int ind = -1;

        for (int i = 0; i < size; i++) {

            if (Objects.equals(arr[i], ele)) {
                ind = i;
            }
        }

        return ind;
    }


    public int size() {
        return size;
    }


    public boolean isEmpty() {
        return size == 0;
    }


    @SuppressWarnings("unchecked")
    public void clear() {

        size = 0;
        capacity = DEFAULT_CAPACITY;

        arr = (T[]) new Object[capacity];
    }


    public void print() {

        for (int i = 0; i < size; i++) {
            System.out.print(arr[i] + " ");
        }

        System.out.println();
    }


    @Override
    public String toString() {

        String res = "[";

        for (int i = 0; i < size; i++) {

            if (i == size - 1) {
                res += arr[i];
            } else {
                res += arr[i] + ", ";
            }
        }

        res += "]";

        return res;
    }


    public static void main(String[] args) {

        CustomArrayListUsingGenerics<Integer> list = new CustomArrayListUsingGenerics<>();

        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);

        System.out.println("Original List: " + list);

        list.insertFirst(5);
        System.out.println("After insertFirst: " + list);

        list.insertAt(15, 2);
        System.out.println("After insertAt: " + list);

        list.deleteFirst();
        System.out.println("After deleteFirst: " + list);

        list.deleteLast();
        System.out.println("After deleteLast: " + list);

        list.updateFirst(100);
        System.out.println("After updateFirst: " + list);

        list.updateLast(400);
        System.out.println("After updateLast: " + list);

        System.out.println("Search 20: " + list.search(20));

        System.out.println("First Index of 20: " + list.firstIndex(20));

        System.out.println("Last Index of 20: " + list.lastIndex(20));

        System.out.println("Current Size: " + list.size());

        System.out.println("Is Empty: " + list.isEmpty());

        list.clear();

        System.out.println("After Clear: " + list);
    }
}

