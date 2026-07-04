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
            System.out.println(node.data);
            for(Node child:node.children){
                System.out.println(child.data + " ");
            }
        }
        for(Node child: node.children){
            printChildren(child);
        }
    }




    public static void main(String[] args) {
        System.out.println("Hello world!");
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