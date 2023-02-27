package org.example;

import java.util.EmptyStackException;

public class StackClass<Type> {

    private class Node {
        Type data;
        Node next;

        public Node(Type data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node top;

    public StackClass() {
        this.top = null;
    }



    public void push(Type data) {
        Node node = new Node(data);
        node.next = top;
        top = node;
    }

    public Type pop() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        Type data = top.data;
        top = top.next;
        return data;
    }

    public Type peek() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        return top.data;
    }
    public boolean isEmpty() {
        return (top == null);
    }
    public void printStack() {
        if (isEmpty()) {
            System.out.println("Empty Stack");
            return;
        }
        Node node = top;
        while (node != null) {
            System.out.print(node.data + " ");
            node = node.next;
        }
        System.out.println();
    }
}
