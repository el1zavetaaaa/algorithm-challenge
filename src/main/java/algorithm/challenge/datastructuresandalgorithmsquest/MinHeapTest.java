package algorithm.challenge.datastructuresandalgorithmsquest;

import java.util.Arrays;

public class MinHeap {
    int capacity = 10;
    int size;

    int [] heap = new int[capacity];

    private int getLeftIndex(int i){return 2*i +1;}
    private int getRightIndex(int i){return 2*i +2;}
    private int getParentIndex(int i){return (i-1)/2;}

    private boolean hasLeftChild(int i){return getLeftIndex(i) < size;}
    private boolean hasRightChild(int i){return getRightIndex(i) < size;}
    private boolean hasParent(int i){return getParentIndex(i) >=0;}

    private int left(int i){ return heap[getLeftIndex(i)];}
    private int right(int i){ return heap[getRightIndex(i)];}
    private int parent(int i){ return heap[getParentIndex(i)];}

    private void swap(int index1, int index2){
        int temp = heap[index1];
        heap[index1] = heap[index2];
        heap[index2] = temp;
    }

    private void ensureCapacity(){
        if (size == capacity){
            heap = Arrays.copyOf(heap, capacity *2);
            capacity *= 2;
        }
    }

    public int peek(){
        if(size == 0) throw new IllegalStateException();
        return heap[0];
    }

    public int poll(){
        if(size == 0) throw new IllegalStateException();
        int head = heap[0];
        heap[0] = heap[size-1];
        size--;
        heapifyDown();
        return head;
    }

    public void add(int i){
        ensureCapacity();
        heap[size] = i;
        size++;
        heapifyUp();
    }

    private void heapifyUp(){
        int index = size - 1;
        while (hasParent(index) && parent(index) > heap[index]){
            swap(getParentIndex(index), index);
            index = getParentIndex(index);
        }
    }

    private void heapifyDown(){
        int index = 0;
        while (hasLeftChild(index)){
            int smallerChildIndex = getLeftIndex(index);
            if(hasRightChild(index) && right(index) < left(index)){
                smallerChildIndex = getRightIndex(index);
            }

            if(heap[index] < heap[smallerChildIndex]){
                break;
            } else {
                swap(index, smallerChildIndex);
            }

            index = smallerChildIndex;
        }
    }

}
