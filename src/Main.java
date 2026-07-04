import java.util.ArrayList;
import java.util.List;

public class Main {
    static void addChild(Node parent, Node child){
        parent.children.add(child);
    }
//    Function to print parents of each node
    static void printParents(Node node, Node parent){
        if(parent == null){
            System.out.println(node.data + " --> null");
        }else{
            System.out.println(node.data + "-->" + parent.data);
        }

        for(Node child:node.children){
            printParents(child,node);
        }
    }

//    Function to print children of each node
    static void printChildren(Node node){
        if(node != null){
            System.out.println(node.data + "->");
            for(Node child:node.children){
                System.out.print(child.data + " ");
            }
            System.out.println();
        }
        for(Node child: node.children){
            printChildren(child);
        }
    }




    public static void main(String[] args) {
        // creating nodes
        Node root = new Node(1);
        Node n2 = new Node(2);
        Node n3 = new Node(3);
        Node n4 = new Node(4);
        Node n5 = new Node(5);
        Node n6 = new Node(6);

        // constructing tree
        addChild(root,n2);
        addChild(root,n3);
        addChild(n2,n4);
        addChild(n2,n5);
        addChild(n3,n6);

        System.out.println("Parents of each node: ");
        printParents(root,null);

        System.out.println("Children of each node: ");
        printChildren(root);
    }
}
class Node{
    int data;
    List<Node> children;

    Node(int x){
        data = x;
        children = new ArrayList<>();
    }
}