import com.sk.MyStack;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        MyStack<Integer> myStack = new MyStack<>();
        System.out.println(myStack.peek());
        myStack.push(1);
        myStack.push(2);
        myStack.push(3);
        myStack.push(4);
        myStack.push(5);
//        System.out.println(myStack);
//        myStack.pop();
//        System.out.println(myStack.peek());
//        System.out.println(myStack);


//        System.out.println(myStack.pop());
//        System.out.println(myStack);
//        System.out.println(myStack.pop());
//        System.out.println(myStack);
    }
}