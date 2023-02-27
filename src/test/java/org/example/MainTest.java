package org.example;

import org.junit.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Scanner;

import static org.junit.Assert.*;


public class MainTest {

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
    @Test
    public void testInvalidInput() {

        ByteArrayInputStream in = new ByteArrayInputStream("abc\n".getBytes());
        System.setIn(in);
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
        Main.main(null);
        assertTrue(outContent.toString().contains("Invalid input. Please enter an integer value."));
    }
}
