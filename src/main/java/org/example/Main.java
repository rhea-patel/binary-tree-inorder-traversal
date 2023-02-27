
package org.example;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args)
    {
        TreeCLass.InorderTraversal tree = new TreeCLass.InorderTraversal();
        Scanner sc = new Scanner(System.in);
        try {
            int n = 0;
            try
            {
                System.out.print("Enter the number of nodes in the tree: ");
                n = sc.nextInt();
            } catch (InputMismatchException e)
            {
                System.out.println("Invalid input. Please enter an integer value.");
            }

            System.out.println("Enter the nodes:");

            for (int i = 0; i < n; i++)
            {
                int node;
                while (true)
                {
                    try {
                        System.out.print("Enter node " + (i+1) + ": ");
                        if (sc.hasNextInt())
                        {
                            node = sc.nextInt();
                            break;
                        }
                        else
                        {
                            System.out.println("Invalid input. Please enter an integer value.");
                            sc.next();
                        }
                    }
                    catch (Exception e)
                    {
                        System.out.println("An error occurred while reading input: " + e.getMessage());
                        sc.next();
                    }
                }
                tree.addNode(node);
            }
            System.out.println("Recursive or Iterative ? R or I");
            String input = sc.next();

            if (input.equals("R"))
            {
                tree.recursiveTraversal(tree.root);
            }
            else if (input.equals("I"))
            {
                tree.iterativeTraversal(tree.root);
            } else {
                throw new IllegalArgumentException("Invalid input. Please enter 'R' or 'I'");
            }
        }
        catch (IllegalArgumentException e)
        {
            System.out.println(e.getMessage());
        }
    }
}
