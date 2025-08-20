import com.sk.tree.Node;
import com.sk.tree.Tree;

import java.util.Collection;
import java.util.function.Function;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Tree tree = new Tree(1);
        tree.getRoot().setLeftChild(new Node(2));
        tree.getRoot().getLeftChild().setLeftChild(new Node(4));
        tree.getRoot().getLeftChild().setRightChild(new Node(5));
        tree.getRoot().setRightChild(new Node(3));
        tree.getRoot().getRightChild().setLeftChild(new Node(6));
        tree.getRoot().getRightChild().setRightChild(new Node(7));

        System.out.println(tree);
        System.out.println("In-order Recursive Traversal");
        tree.inOrderRecursiveTraversal(tree.getRoot());
        System.out.println();
        System.out.println("In-order Non-Recursive Traversal");
        tree.inOrderNonRecursiveTraversal(tree.getRoot()).forEach(node -> System.out.print(node.getData() + "->"));
        System.out.println();
        System.out.println("Pre-order Recursive Traversal");
        tree.preOrderRecursiveTraversal(tree.getRoot());
        System.out.println();
        System.out.println("Pre-order Non-Recursive Traversal");
        tree.preOrderNonRecursiveTraversal(tree.getRoot()).forEach(node -> System.out.print(node.getData()+"->"));
        System.out.println("Post-order Recursive Traversal");
        tree.postOrderRecursiveTraversal(tree.getRoot());
        System.out.println();
        System.out.println("Post-order Non-Recursive Traversal");
        tree.postOrderNonRecursiveTraversal(tree.getRoot()).forEach(node -> System.out.print(node.getData()+"->"));
        System.out.println();
        System.out.println("Leve order traversal");
        //tree.levelOrderTraversal(tree.getRoot()).stream().flatMap(Collection::sblexportream).forEach(node -> System.out.print(node.getData()+"->"));
    }
}