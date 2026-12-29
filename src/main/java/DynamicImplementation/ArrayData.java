package DynamicImplementation;


//This is a Generic Dynamic Array Data structure which works similar to as ArrayList in Collection framework.

@SuppressWarnings("unchecked")
public class ArrayData<T> {
    T a[] = (T[]) new Object[10];
    int t = -1;

    public ArrayData() {
    }

    public ArrayData(int capacity) {
        a = (T[]) new Object[capacity];
    }

    public void insert(T ele) {
        t++;
        if (t == a.length) {
            a = copy();
        }
        a[t] = ele;
    }

    public T[] copy() {
        int k = t * (3 / 2) + 1;
        T b[] = (T[]) new Object[k];
        for (int i = 0; i < t; i++) {
            b[i] = a[i];
        }
        return b;
    }

    public void insertFirst(T ele) {
        t++;
        if (t == a.length) {
            a = copy();
        }
        for (int i = t - 1; i >= 0; i--) {
            a[i + 1] = a[i];
        }
        a[0] = ele;
    }

    public void insertAt(T ele, int index) {
        t++;
        if (index == t) {
            t--;
            insert(ele);
        } else {
            if (index > t) {
                throw new ArrayIndexOutOfBoundsException(index + " is out of bounds for length " + (t));
            }
            if (t == a.length) {
                a = copy();
            }
            for (int i = t - 1; i >= 0; i--) {
                a[i + 1] = a[i];
                if (i == index) {
                    a[i] = ele;
                    break;
                }
            }
        }
    }

    public void insertAll(ArrayData<T> ob) {
        int n = ob.size();
        if (t + n + 1 > a.length) {
            T b[] = (T[]) new Object[t + n + 1];
            for (int i = 0; i <= t; i++) {
                b[i] = a[i];
            }
            a = b;
        }
        for (int j = 0; j < n; j++) {
            a[++t] = ob.get(j);
        }
    }

    public void insertAllAt(ArrayData<T> ob, int index) {
        int n = ob.size();
        T b[] = (T[]) new Object[t + n + 1];
        int k = 0;
        for (int i = 0; i <= t; i++) {
            if (i == index) {
                for (int j = 0; j < n; j++) {
                    b[k++] = ob.get(j);
                }
                b[k++] = a[i];
            } else {
                b[k++] = a[i];
            }
        }
        t += n;
        a = b;
    }

    public void deleteLast() {
        if (isEmpty()) {
            System.out.println("ArrayData is Empty");
        } else {
            a[t] = null;
            t--;
        }
    }

    public void deleteFirst() {
        if (isEmpty()) {
            System.out.println("ArrayData is Empty");
        } else {
            for (int i = 1; i <= t; i++) {
                a[i - 1] = a[i];
            }
            deleteLast();
        }
    }

    public void deleteEle(T ele) {
        if (isEmpty()) {
            System.out.println("ArrayData is Empty");
        } else {
            int c = 0;
            for (int right = 0, left = 0; right <= t; right++) {
                if (a[right] != ele) {
                    T temp = a[right];
                    a[right] = a[left];
                    a[left] = temp;
                    left++;
                } else {
                    c++;
                }
            }
            t -= c;
        }
    }

    public void deleteAt(int index) {
        if (index > t) {
            throw new ArrayIndexOutOfBoundsException(index + " is out of bounds for length " + (t + 1));
        } else {
            for (int i = index; i < t; i++) {
                a[i] = a[i + 1];
            }
            t--;
        }
    }

    public void deleteAll(ArrayData<T> ob) {
        for (int i = 0; i < ob.size(); i++) {
            deleteEle(ob.get(i));
        }
    }

    public void updateFirst(T ele) {
        a[0] = ele;
    }

    public void updateLast(T ele) {
        a[t] = ele;
    }

    public void update(T old, T ele) {
        for (int i = 0; i <= t; i++) {
            if (a[i] == old) {
                a[i] = ele;
            }
        }
    }

    public void updateAt(T ele, int index) {
        if (index < 0 || index > t) {
            throw new ArrayIndexOutOfBoundsException(index + " is out of bounds for length " + (t + 1));
        }
        for (int i = 0; i <= t; i++) {
            if (i == index) {
                a[i] = ele;
            }
        }
    }

    public boolean search(T ele) {
        for (T i : a) {
            if (i == ele)
                return true;
        }
        return false;
    }

    public int firstIndex(T ele) {
        for (int i = 0; i <= t; i++) {
            if (a[i] == ele)
                return i;
        }
        return -1;
    }

    public int lastIndex(T ele) {
        int ind = -1;
        for (int i = 0; i <= t; i++) {
            if (a[i] == ele)
                ind = i;
        }
        return ind;
    }

    public int size() {
        return t + 1;
    }

    public T get(int ind) {
        return a[ind];
    }

    public boolean isEmpty() {
        return t == -1;
    }

    public String toString() {
        String res = "[";
        for (int i = 0; i <= t; i++) {
            if (i == t)
                res += a[i];
            else
                res += a[i] + ", ";
        }
        res += "]";
        return res;
    }


    public static void main(String[] args) {

    }
}
