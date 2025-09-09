package Commands;

import Turtle.Turtle;

public class Zigzag_Command implements Command {
    @Override
    public void execute(Turtle t) {
        for (int i = 0; i < 5; i++) {
            t.forward(50);
            t.turnRight(90);
            t.forward(50);
            t.turnLeft(90);
        }
    }

    @Override
    public String getName() {
        return "ZigZag";
    }
}
