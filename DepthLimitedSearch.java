import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class DepthLimitedSearch {

    private Stack<Node> stack;
    private int numberOfNodes;
    private static final int MAX_DEPTH = 3;

    public DepthLimitedSearch(int numberOfNodes) {
        this.numberOfNodes = numberOfNodes;
        stack = new Stack<>();
    }

    public void search(Node startNode) {
        stack.push(startNode);

        while (!stack.isEmpty()) {
            Node currentNode = stack.pop();

            if (currentNode.isGoalNode()) {
                return;
            }

            if (currentNode.getDepth() < MAX_DEPTH) {
                for (Node childNode : currentNode.getChildren()) {
                    stack.push(childNode);
                }
            }
        }
    }

    public static void main(String[] args) {
        DepthLimitedSearch dls = new DepthLimitedSearch(5);
        Node startNode = new Node(0);

        dls.search(startNode);
    }
}

class Node {

    private int value;
    private int depth;
    private List<Node> children;

    public Node(int value) {
        this.value = value;
        depth = 0;
        children = new ArrayList<>();
    }

    public void addChild(Node childNode) {
        children.add(childNode);
    }

    public boolean isGoalNode() {
        return value == 5;
    }

    public int getDepth() {
        return depth;
    }

    public List<Node> getChildren() {
        return children;
    }
} 
    

