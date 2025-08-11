package com.cluster;

import java.util.Stack;

public class StackDemo2 {
	public static void main(String[] args) {

		// create an object of stack
		Stack stack = new Stack();
		
		// adding values to stack
		stack.push(1);
		stack.push(3);
		stack.push(2);
		stack.push(5);
		stack.push(4);
		
		System.out.println("The elements in stack are: " + stack);
		
		// peek() retrieves the object at the top of the stack without removing it from the stack
		System.out.println("Element at the top of stack is: " + stack.peek());
		
		// pop() retrieves the object at the top of the stack and removes it from the stack
		System.out.println("The element popped out of the stack is: " + stack.pop());
		
		System.out.println("The elements in stack after popping: " + stack);

		
		

	}

}
