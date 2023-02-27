package org.example;
public class ListClass
{
    public Node root = null;
    public Node lastNode = null;
    public void addData(String data)
    {
        Node newNode = new Node(data);
        if(root == null)
        {
            root = newNode;
            lastNode = newNode;


        } else
        {
            lastNode.node = newNode;
            lastNode = newNode;
        }
    }
    public void displayData()
    {
        Node currentNode = root;
        if (root == null)
        {
            System.out.println("Empty List");
            return;
        }
        System.out.println("Inorder Traversal: ");
        while (currentNode != null)
        {
            System.out.print(currentNode.dataInput + " ");
            currentNode = currentNode.node;
        }
        System.out.println();
    }
}