package Program;
import Commands.*;
import Drawing.Canvas;
import Geometry.Point;
import Turtle.Turtle;

import javax.swing.*;
import java.util.Scanner;

public class App {
    private Turtle turtle;
    private Canvas canvas;
    private Command[] commands;

    public App() {
        canvas = new Canvas();
        turtle = new Turtle(new Point(100,100), 0, canvas);
        commands = new Command[] { new Square_Command(), new Zigzag_Command() };

        JFrame f = new JFrame("Turtle Drawing");
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.add(canvas);
        f.setSize(500,500);
        f.setVisible(true);
    }

    public void run() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Available drawing commands:");
        for (int i=0; i<commands.length; i++) {
            System.out.println((i+1) + ". " + commands[i].getName());
        }

        System.out.print("Choose a command: ");
        int choice = scanner.nextInt();

        if (choice >= 1 && choice <= commands.length) {
            commands[choice-1].execute(turtle);
        } else {
            System.out.println("Invalid choice.");
        }
        scanner.close();
    }
}
