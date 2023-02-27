package org.example;

import org.junit.Test;

import static org.junit.Assert.*;


public class MainTest {

    @Test
    public void addNode() {
        TreeCLass.InorderTraversal tree = new TreeCLass.InorderTraversal();

        tree.addNode(50);
        tree.addNode(25);
        tree.addNode(75);

        assertEquals(50, tree.root.value);
        assertEquals(25, tree.root.lNode.value);
        assertEquals(75, tree.root.rNode.value);
    }
    @Test
    public void testInputNodes()
    {
        int n = 5;
        String input = "10 5 18 3 8";
        ByteArrayInputStream in = new ByteArrayInputStream(input.getBytes());
        System.setIn(in);
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < n; i++) {
            int node = sc.nextInt();
            assertEquals(node, new int[] {10, 5, 18, 3, 8}[i]);
        }
    }

    @Test
    public void testInputIsValid() {
        ByteArrayInputStream in = new ByteArrayInputStream("R".getBytes());
        System.setIn(in);
        Scanner sc = new Scanner(System.in);

        String input = sc.next();
        assertTrue(input.equals("R") || input.equals("I"));
    }
    }
