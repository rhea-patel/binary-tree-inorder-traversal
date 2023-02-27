package org.example;

public class TreeCLass
{
    static class Node
    {
        int value;
        Node lNode;
        Node rNode;
        Node(int value)
        {
            this.value = value;
            lNode = null;
            rNode = null;
        }
    }
    static class InorderTraversal
    {
        Node root;

        InorderTraversal() {
            root = null;
        }

        void addNode(int value)
        {
            Node newNode = new Node(value);

            if (root == null)
            {
                root = newNode;
                return;
            }

            Node currentNode = root;
            Node pNode;

            while (true)
            {
                pNode = currentNode;

                if (value > currentNode.value)
                {
                    currentNode = currentNode.rNode;
                    if (currentNode == null)
                    {
                        pNode.rNode = newNode;
                        return;
                    }
                }
                else
                {
                    currentNode = currentNode.lNode;
                    if (currentNode == null)
                    {
                        pNode.lNode = newNode;
                        return;
                    }
                }
            }
        }
        void recursiveTraversal(Node node)
        {
            if (node != null)
            {
                recursiveTraversal(node.lNode);
                System.out.print(node.value + " ");
                recursiveTraversal(node.rNode);
            }
        }
        public void iterativeTraversal(Node current_node)
        {
            ListClass IO = new ListClass();
            StackClass s = new StackClass();
            while (true)
            {
                if (current_node != null)
                {
                    s.push(current_node);
                    current_node = current_node.lNode;
                }
                else
                {
                    if (s.isEmpty()) break;
                    current_node = (Node) s.peek();
                    IO.addData(String.valueOf(current_node.value));
                    s.pop();
                    current_node = current_node.rNode;
                }
            }
            IO.displayData();
        }

    }
}
