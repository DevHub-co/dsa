package dsa.stacks.client;


import dsa.stacks.api.Stack;

public class Main {

    public static void main(String[] args) {
        Stack<String> stack = new Stack<>();
        stack.push("1");
        stack.push("2");
        stack.push("3");
        stack.push("4");
        stack.pop();
        stack.forEach(System.out::println);
        //stack.iterating(System.out::println);

        Stack<Integer> intStack = new Stack<>();
        intStack.push(1);
        intStack.push(2);
        intStack.push(3);
        intStack.push(4);
        intStack.iterating(System.out::println);
    }
}
