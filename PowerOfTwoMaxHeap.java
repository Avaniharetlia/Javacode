import java.util.Arrays;
import java.util.NoSuchElementException;
import java.util.Random;

/**
 * Power-of-two max heap (d-ary heap where d = 2^childrenExponent).
 * Generic, performant array-backed implementation.
 *
 * Complexity:
 *  - insert: O(log_d n) comparisons/moves (depth decreases as d increases).
 *  - popMax: O(d * log_d n) worst-case because each level we scan up to d children.
 *
 * Note on large childrenExponent: scanning d children can be expensive if d is huge.
 * We allow childrenExponent up to 30 (d <= 1<<30). If you pass a bigger exponent,
 * constructor throws IllegalArgumentException.
 */
public final class PowerOfTwoMaxHeap<E extends Comparable<? super E>> {

    private static final int DEFAULT_CAPACITY = 16;
    private Object[] elements;            // backing array (Object[] for generics performance)
    private int size;                     // number of elements in heap
    private final int childrenExponent;   // descriptive parameter (was 'x' in prompt)
    private final int childrenPerNode;    // d = 2^childrenExponent

    /**
     * Construct a heap with branching factor 2^childrenExponent.
     *
     * @param childrenExponent exponent (must be >= 0 and <= 30)
     */
    public PowerOfTwoMaxHeap(int childrenExponent) {
        if (childrenExponent < 0) {
            throw new IllegalArgumentException("childrenExponent must be >= 0");
        }
        // protect against huge shifts and absurd branching factors
        if (childrenExponent > 30) {
            throw new IllegalArgumentException("childrenExponent too large; risk of enormous branching factor. "
                    + "Please use exponent <= 30.");
        }
        this.childrenExponent = childrenExponent;
        this.childrenPerNode = 1 << childrenExponent; // safe because childrenExponent <= 30
        this.elements = new Object[DEFAULT_CAPACITY];
        this.size = 0;
    }

    /** Inserts a non-null element into the heap. */
    public void insert(E value) {
        if (value == null) throw new NullPointerException("null elements not supported");
        if (size == elements.length) grow();
        int idx = size++;
        elements[idx] = value;
        percolateUp(idx);
    }

    /**
     * Removes and returns the maximum element (root).
     * Throws NoSuchElementException if heap is empty.
     */
    @SuppressWarnings("unchecked")
    public E popMax() {
        if (size == 0) throw new NoSuchElementException("heap is empty");
        E max = (E) elements[0];
        E last = (E) elements[--size];
        elements[size] = null; // avoid loitering
        if (size > 0) {
            elements[0] = last;
            percolateDown(0);
        }
        return max;
    }

    /** Returns the max without removing, or null if empty. */
    @SuppressWarnings("unchecked")
    public E peek() {
        return size == 0 ? null : (E) elements[0];
    }

    public int size() { return size; }
    public boolean isEmpty() { return size == 0; }

    // --- internal helpers ---

    /**
     * Percolate inserted element at index 'idx' upward until heap property restored.
     * Uses copying rather than swapping to minimize writes.
     */
    @SuppressWarnings("unchecked")
    private void percolateUp(int idx) {
        E current = (E) elements[idx];
        while (idx > 0) {
            int parentIndex = (idx - 1) / childrenPerNode;
            E parentValue = (E) elements[parentIndex];
            if (current.compareTo(parentValue) <= 0) break;
            // move parent down, we'll place current at parentIndex or higher on next iteration
            elements[idx] = parentValue;
            idx = parentIndex;
        }
        elements[idx] = current;
    }

    /**
     * Percolate element at index 'idx' downward until heap property restored.
     * At each node we scan up to childrenPerNode children (but only the actually-present ones).
     */
    @SuppressWarnings("unchecked")
    private void percolateDown(int idx) {
        E current = (E) elements[idx];

        while (true) {
            long firstChildIndexLong = (long) idx * childrenPerNode + 1L;
            if (firstChildIndexLong >= size) break; // no children

            int firstChildIndex = (int) firstChildIndexLong;
            // number of actually-present children for this parent
            int availableChildren = Math.min(childrenPerNode, size - firstChildIndex);

            // find the largest child among the available children
            int bestChildIndex = firstChildIndex;
            E bestChildValue = (E) elements[firstChildIndex];
            for (int k = 1; k < availableChildren; ++k) {
                int ci = firstChildIndex + k;
                E child = (E) elements[ci];
                if (child.compareTo(bestChildValue) > 0) {
                    bestChildValue = child;
                    bestChildIndex = ci;
                }
            }

            // if the best child is <= current, heap property satisfied
            if (bestChildValue.compareTo(current) <= 0) break;

            // move best child up and continue percolating down from that child's index
            elements[idx] = bestChildValue;
            idx = bestChildIndex;
        }
        elements[idx] = current;
    }

    /** Grow backing array (amortized doubling / 1.5x for larger sizes). */
    private void grow() {
        int oldCap = elements.length;
        int newCap = oldCap < 64 ? oldCap * 2 : oldCap + (oldCap >> 1);
        elements = Arrays.copyOf(elements, newCap);
    }

    // --- Simple tests in main ---
    public static void main(String[] args) {
        System.out.println("PowerOfTwoMaxHeap quick test.");

        testWithExponent(0, 100);    // d = 1 (degenerate chain)
        testWithExponent(1, 1000);   // binary heap
        testWithExponent(3, 2000);   // 8-ary heap
        testWithExponent(10, 5000);  // 1024-ary heap (large branching but reasonable for these sizes)
        testExceptionCases();

        System.out.println("All quick tests passed.");
    }

    private static void testWithExponent(int exponent, int elementsToInsert) {
        long children = 1L << exponent;
        System.out.printf("Test: exponent=%d (children=%d), insert %d random ints...%n",
                exponent, children, elementsToInsert);

        PowerOfTwoMaxHeap<Integer> heap = new PowerOfTwoMaxHeap<>(exponent);
        Random rnd = new Random(0xC0FFEE);
        for (int i = 0; i < elementsToInsert; ++i) {
            heap.insert(rnd.nextInt(Integer.MAX_VALUE));
        }

        // pop all and ensure non-increasing sequence
        int prev = Integer.MAX_VALUE;
        int count = 0;
        while (!heap.isEmpty()) {
            int v = heap.popMax();
            if (v > prev) {
                throw new AssertionError("Heap property violated: popped " + v + " after " + prev);
            }
            prev = v;
            ++count;
        }
        if (count != elementsToInsert) {
            throw new AssertionError("Count mismatch: expected " + elementsToInsert + " got " + count);
        }
        System.out.println(" OK");
    }

    private static void testExceptionCases() {
        try {
            new PowerOfTwoMaxHeap<Integer>(-1);
            throw new AssertionError("Expected IllegalArgumentException for negative exponent");
        } catch (IllegalArgumentException ex) {
            // expected
        }

        try {
            new PowerOfTwoMaxHeap<Integer>(31); // above allowed threshold
            throw new AssertionError("Expected IllegalArgumentException for too-large exponent");
        } catch (IllegalArgumentException ex) {
            // expected
        }

        // test pop on empty - expect NoSuchElementException
        PowerOfTwoMaxHeap<Integer> h = new PowerOfTwoMaxHeap<>(1);
        try {
            h.popMax();
            throw new AssertionError("Expected NoSuchElementException on popMax() when empty");
        } catch (NoSuchElementException ex) {
            // expected
        }
    }
}
