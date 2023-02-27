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
    }
