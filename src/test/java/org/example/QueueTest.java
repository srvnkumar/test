package org.example;

import static org.junit.jupiter.api.Assertions.*;

class QueueTest {

    @org.junit.jupiter.api.Test
    void enqueue() {
        Queue queue = new Queue(5);
        try {
            queue.enqueue(10);
        }catch (Exception e){

        }
         assertEquals(10,queue.peek());


    }

    @org.junit.jupiter.api.Test
    void dequeue() {
        Queue queue = new Queue(5);
        try {
            queue.enqueue(10);
            queue.enqueue(20);
            queue.dequeue();
        }catch (Exception e){

        }
        assertEquals(20,queue.peek());

    }


}