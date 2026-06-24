package org.example;

import java.util.Arrays;

public class Queue {
    final private int[] data;
    private int front;
    private int rear;
    private int size;

    public  Queue(int capacity){
        data = new int[capacity];
        front = 0;
        rear = -1;
        size = 0;
    }

    public void enqueue(int value) throws Exception {
        if(rear == size){
            throw new Exception("Queue is full");
        }
        data[++rear] = value;
        size++;
        System.out.println(this);

    }

    public void dequeue() throws Exception {
        if( front == size || front > rear){
            System.out.println("The queue is empty");
            throw new Exception("The queue is empty");
        }
        int value = data[front++];
        size--;
        System.out.println("The dequeued value is "+ value);
        System.out.println(this);
    }

    public int peek(){
        if(front != size && front != rear){
            System.out.println("The peek value is "+ data[front]);
        }
        return data[front];
    }

    @Override
    public String toString() {
        return "Queue{" +
                "data=" + Arrays.toString(data) +
                ", front=" + front +
                ", rear=" + rear +
                ", size=" + size +
                '}';
    }
}
